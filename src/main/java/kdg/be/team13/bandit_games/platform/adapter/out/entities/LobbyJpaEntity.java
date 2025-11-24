package kdg.be.team13.bandit_games.platform.adapter.out.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "lobbies")
public class LobbyJpaEntity {

    @Id
    private UUID id;

    private UUID gameId;
    private UUID hostId;
    private String status;

    @ElementCollection
    @CollectionTable(name = "lobby_players", joinColumns = @JoinColumn(name = "lobby_id"))
    @Column(name = "player_id")
    private List<UUID> players = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "lobby_invited_players", joinColumns = @JoinColumn(name = "lobby_id"))
    @Column(name = "invited_player_id")
    private List<UUID> invitedPlayers = new ArrayList<>();

    public LobbyJpaEntity() {}

    public LobbyJpaEntity(UUID id, UUID gameId, UUID hostId, String status) {
        this.id = id;
        this.gameId = gameId;
        this.hostId = hostId;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getGameId() {
        return gameId;
    }

    public void setGameId(UUID gameId) {
        this.gameId = gameId;
    }

    public UUID getHostId() {
        return hostId;
    }

    public void setHostId(UUID hostId) {
        this.hostId = hostId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<UUID> getPlayers() {
        return players;
    }

    public void setPlayers(List<UUID> players) {
        this.players = players;
    }

    public List<UUID> getInvitedPlayers() {
        return invitedPlayers;
    }

    public void setInvitedPlayers(List<UUID> invitedPlayers) {
        this.invitedPlayers = invitedPlayers;
    }
}
