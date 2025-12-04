package kdg.be.team13.bandit_games.platform.domain;

import kdg.be.team13.bandit_games.common.DomainEvent;
import kdg.be.team13.bandit_games.common.GameStartedEvent;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Lobby {

    private final LobbyId id;
    private final GameId gameId;
    private final PlayerId hostId;

    private final List<PlayerId> players;
    private final List<PlayerId> invitedPlayers;

    private LobbyStatus status;

    private List<DomainEvent> events = new ArrayList<>();

    private final int maxPlayers = 2;

    private Lobby(LobbyId id, GameId gameId, PlayerId hostId) {
        this.id = id;
        this.gameId = gameId;
        this.hostId = hostId;

        this.players = new ArrayList<>();
        this.invitedPlayers = new ArrayList<>();

        this.players.add(hostId);
        this.status = LobbyStatus.WAITING;
    }

    public Lobby(LobbyStatus status, LobbyId id, GameId gameId, PlayerId hostId, List<PlayerId> players, List<PlayerId> invitedPlayers) {
        this.status = status;
        this.id = id;
        this.gameId = gameId;
        this.hostId = hostId;
        this.players = new ArrayList<>(players);
        this.invitedPlayers = new ArrayList<>(invitedPlayers);
    }

    public static Lobby create(PlayerId hostId, GameId gameId) {
        return new Lobby(LobbyId.newId(), gameId, hostId);
    }

    // -------------------------
    // INVITE LOGIC
    // -------------------------

    public void invite(PlayerId targetPlayerId) {
        if (status != LobbyStatus.WAITING) {
            throw new IllegalStateException("Can only invite while lobby is WAITING.");
        }

        if (targetPlayerId.equals(hostId)) {
            throw new IllegalArgumentException("Host cannot invite themselves.");
        }

        if (invitedPlayers.contains(targetPlayerId)) {
            return; // already invited
        }

        invitedPlayers.add(targetPlayerId);
    }

    // -------------------------
    // JOIN LOGIC (invite required)
    // -------------------------

    public void join(PlayerId playerId) {
        if (status != LobbyStatus.WAITING)
            throw new IllegalStateException("Cannot join lobby that is not WAITING.");

        if (!invitedPlayers.contains(playerId)) {
            throw new IllegalStateException("Player is not invited to this lobby.");
        }

        if (players.size() >= maxPlayers)
            throw new IllegalStateException("Lobby is full.");

        if (players.contains(playerId))
            return; // already joined

        players.add(playerId);
        invitedPlayers.remove(playerId);

        if (players.size() == maxPlayers) {
            status = LobbyStatus.READY;
        }
    }

    // -------------------------
    // LEAVE LOGIC
    // -------------------------

    public void leave(PlayerId playerId) {
        if (!players.contains(playerId))
            return;

        // Host leaves -> cancel lobby
        // don't delete the lobby for now
        if (playerId.value().equals(hostId)) {
            status = LobbyStatus.CANCELLED;
            players.clear();
            return;
        }

        // Regular player leaves
        players.remove(playerId);

        if (players.isEmpty()) {
            status = LobbyStatus.CANCELLED;
            return;
        }

        if (players.size() < maxPlayers) {
            status = LobbyStatus.WAITING;
        }
    }

    // -------------------------
    // START GAME
    // -------------------------

    public void startGame(MatchType matchType, AiDifficulty  aiDifficulty) {
        if (status != LobbyStatus.READY)
            throw new IllegalStateException("Cannot start unless lobby is READY.");

        if(matchType == MatchType.HUMAN_VS_AI || matchType == MatchType.AI_VS_AI){
            String difficulty = aiDifficulty.toString();
            events.add(new GameStartedEvent(
                    LocalDateTime.now(),
                    players.stream().map(PlayerId::value).toList(),
                    matchType.name(),
                    difficulty
            ));
        }
        else
            events.add(new GameStartedEvent(
                    LocalDateTime.now(),
                    players.stream().map(PlayerId::value).toList(),
                    matchType.name(),
                    aiDifficulty.toString()
            ));
        status = LobbyStatus.STARTED;

    }

    public void removeInvitation(PlayerId playerId) {
        if (!invitedPlayers.contains(playerId)) {
            throw new IllegalArgumentException("Player is not invited to this lobby.");
        }

        invitedPlayers.remove(playerId);
    }


    // ----- Getters -----

    public LobbyId id() { return id; }
    public GameId gameId() { return gameId; }
    public PlayerId hostId() { return hostId; }
    public LobbyStatus status() { return status; }
    public List<PlayerId> players() { return List.copyOf(players); }
    public List<PlayerId> invitedPlayers() { return List.copyOf(invitedPlayers); }

    public List<DomainEvent> getEvents() {return events;
    }
}
