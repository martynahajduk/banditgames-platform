package kdg.be.team13.bandit_games.platform.adapter.out.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(schema = "kdg_platform", name = "players")
public class PlayerJpaEntity {
    @Id
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String surname;

    @Column(nullable = false, unique = true)
    private String username;

    @ElementCollection
    @CollectionTable(
            name = "player_friends",
            schema = "kdg_platform",
            joinColumns = @JoinColumn(name = "player_id")
    )
    @Column(name = "friend_id")
    private List<UUID> friendIds = new ArrayList<>();

    @ElementCollection
    @CollectionTable(
            name = "player_pending_invitations",
            schema = "kdg_platform",
            joinColumns = @JoinColumn(name = "player_id")
    )
    @Column(name = "sender_id")
    private List<UUID> pendingInvitationIds = new ArrayList<>();

    @ElementCollection
    @CollectionTable(
            name = "player_favourite_games",
            schema = "kdg_platform",
            joinColumns = @JoinColumn(name = "player_id")
    )
    @Column(name = "game_id")
    private List<UUID> favouriteGameIds = new ArrayList<>();

    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EarnedAchievementJpaEntity> earnedAchievements = new ArrayList<>();

    @ElementCollection
    @CollectionTable(
            name = "player_lobby_invitations",
            schema = "kdg_platform",
            joinColumns = @JoinColumn(name = "player_id")
    )
    @Column(name = "lobby_id")
    private List<UUID> lobbyInvitationIds = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "player_id", referencedColumnName = "id")
    private List<PlayerStatsJpaEntity> stats = new ArrayList<>();

    public PlayerJpaEntity(UUID id, String name, String surname, String username) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.username = username;
    }

    public PlayerJpaEntity() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public List<UUID> getLobbyInvitationIds() {
        return lobbyInvitationIds;
    }

    public void setLobbyInvitationIds(List<UUID> lobbyInvitationIds) {
        this.lobbyInvitationIds = lobbyInvitationIds;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<UUID> getFriendIds() {
        return friendIds;
    }

    public void setFriendIds(List<UUID> friendIds) {
        this.friendIds = friendIds;
    }

    public List<UUID> getFavouriteGameIds() {
        return favouriteGameIds;
    }

    public void setFavouriteGameIds(List<UUID> favouriteGameIds) {
        this.favouriteGameIds = favouriteGameIds;
    }

    public List<UUID> getPendingInvitationIds() {
        return pendingInvitationIds;
    }

    public void setPendingInvitationIds(List<UUID> pendingInvitationIds) {
        this.pendingInvitationIds = pendingInvitationIds;
    }

    public List<EarnedAchievementJpaEntity> getEarnedAchievements() {
        return earnedAchievements;
    }

    public void setEarnedAchievements(List<EarnedAchievementJpaEntity> earnedAchievements) {
        this.earnedAchievements.clear();
        this.earnedAchievements.addAll(earnedAchievements);

    }

    public List<PlayerStatsJpaEntity> getStats () {
        return stats;
    }

    public void setStats (List < PlayerStatsJpaEntity > stats) {
        this.stats = new ArrayList<>(stats);
    }
}
