package kdg.be.team13.bandit_games.platform.domain;

import java.time.LocalDateTime;
import java.util.*;

public class Player {
    private final PlayerId id;
    private String name;
    private String surname;
    private String username;
    private List<GameId> favouriteGames = new ArrayList<>();
    private Map<AchievementId, LocalDateTime> achievements = new HashMap<>();
    private List<PlayerId> friends = new ArrayList<>();
    private List<PlayerId> pendingInvitations = new ArrayList<>();
    private List<UUID> lobbyInvitations = new ArrayList<>();
    private List<PlayerStats> stats = new ArrayList<>();


    public Player(PlayerId id, String username, String surname, String name) {
        this.id = id;
        this.username = username;
        this.surname = surname;
        this.name = name;
        initializeStats();
    }

    public Player(PlayerId id, String name, String surname, String username, List<GameId> favouriteGames,
                  Map<AchievementId, LocalDateTime> achievements,
                  List<PlayerId> friends, List<PlayerId> pendingInvitations,
                  List<UUID> lobbyInvitations, List<PlayerStats> stats) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.favouriteGames = favouriteGames;
        this.achievements = new HashMap<>(achievements);
        this.friends = friends;
        this.pendingInvitations = pendingInvitations;
        this.lobbyInvitations = lobbyInvitations;
        this.stats.addAll(stats);
    }

    public void updateStats(GameSession session, String winnerId, boolean isDraw) {
        PlayerStats stats = statsFor(session.getMatchType());

        if (isDraw) {
            stats.recordDraw();
            return;
        }

        if (this.id.value().toString().equals(winnerId)) {
            stats.recordWin();
        } else {
            stats.recordLoss();
        }
    }

    public PlayerStats statsFor(MatchType matchType) {
        return stats.stream()
                .filter(s -> s.getMatchType() == matchType)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "Player does not have stats for match type: " + matchType));
    }



    public static Player create(String username, String surname, String name) {
        return new Player(PlayerId.newId(), username, surname, name);
    }

    private void initializeStats() {
        stats.add(PlayerStats.create(this.id, MatchType.HUMAN_VS_HUMAN));
        stats.add(PlayerStats.create(this.id, MatchType.HUMAN_VS_AI));
    }

    public void sendFriendRequest(Player targetPlayer) {
        if (targetPlayer.id.value().equals(this.id.value())) {
            throw new IllegalArgumentException("Cannot send friend request to yourself");
        }
        if (this.friends.contains(targetPlayer.id)){
            throw new IllegalArgumentException("Already friends with this player");
        }
        if (targetPlayer.pendingInvitations.contains(this.id)){
            throw new IllegalArgumentException("Friend request already sent and pending!");
        }
        targetPlayer.pendingInvitations.add(this.id);
    }

    public void acceptFriendRequest(PlayerId senderId) {
        if (!this.pendingInvitations.contains(senderId)){
            throw new IllegalArgumentException("No pending invitation from this player");
        }
        this.pendingInvitations.remove(senderId);
        if (!this.friends.contains(senderId)) {
            this.friends.add(senderId);
        }
    }

    public void declineFriendRequest(PlayerId senderId) {
        if (!this.pendingInvitations.contains(senderId)) {
            throw new IllegalArgumentException("No pending invitation from this player");
        }

        this.pendingInvitations.remove(senderId);
    }

    public void addFriend(PlayerId friendId) {
        if (friendId.equals(this.id.value())){
            throw new IllegalArgumentException("Cannot add yourself as friend");
        }
        if (friends.contains(friendId)) {
            throw new IllegalArgumentException("Already friends");
        }
        friends.add(friendId);
    }

    public void removeFriend(PlayerId friendId) {
        if (!friends.contains(friendId)) {
            throw new IllegalArgumentException("Not friends with this player");
        }
        friends.remove(friendId);
    }

    public void addFavouriteGame(GameId gameId) {
        if (!favouriteGames.contains(gameId))
            favouriteGames.add(gameId);
    }


//    public boolean isFriendsWith(UUID friendId) {
//        return friends.contains(friendId);
//    }
public boolean isFriendsWith(String friendId) {
    return friends.stream()
            .anyMatch(friend -> friend.value().toString().equals(friendId));
}

    public void removeFavouriteGame(GameId gameId) {
        favouriteGames.remove(gameId);
    }


    public void receiveLobbyInvitation(UUID lobbyId) {
        if (lobbyInvitations.contains(lobbyId)) {
            throw new IllegalArgumentException("Lobby invitation already exists");
        }
        lobbyInvitations.add(lobbyId);
    }

    public void acceptLobbyInvitation(UUID lobbyId) {
        if (!hasLobbyInvitation(lobbyId)){
            throw new IllegalStateException("Player does not have invitation to this lobby");
        }

        if (!lobbyInvitations.contains(lobbyId)) {
            throw new IllegalArgumentException("No lobby invitation found");
        }
        lobbyInvitations.remove(lobbyId);
    }

    public void rejectLobbyInvitation(UUID lobbyId) {
        if (!hasLobbyInvitation(lobbyId)) {
            throw new IllegalStateException("Player does not have invitation to this lobby");
        }

        if (!lobbyInvitations.contains(lobbyId)) {
            throw new IllegalArgumentException("No lobby invitation found");
        }
        lobbyInvitations.remove(lobbyId);
    }

    public void acquireAchievement(AchievementId achievementId, LocalDateTime earnedAt) {
        if (!achievements.containsKey(achievementId)){
            achievements.put(achievementId, earnedAt);
        }else{
            throw new IllegalArgumentException("Achievement already acquired");
        }
    }

    public boolean hasLobbyInvitation(UUID lobbyId) {
        return lobbyInvitations.contains(lobbyId);
    }

    public List<UUID> getLobbyInvitations() {
        return lobbyInvitations;
    }

    public PlayerId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getUsername() {
        return username;
    }

    public List<PlayerId> getPendingInvitations() {
        return new ArrayList<>(pendingInvitations);
    }

    public List<PlayerId> getFriends() {
        return new ArrayList<>(friends);
    }

    public List<GameId> getFavouriteGames() {
        return new ArrayList<>(favouriteGames);
    }

    public Map<AchievementId, LocalDateTime> getAchievements() {
        return new HashMap<>(achievements);
    }

    // new getter for stats
    public List<PlayerStats> getStats() {
        return new ArrayList<>(stats);
    }
}
