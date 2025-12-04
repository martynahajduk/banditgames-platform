package kdg.be.team13.bandit_games.platform.adapter.out.entities;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(schema = "kdg_platform", name = "achievements")
public class AchievementJpaEntity {

    @Id
    private UUID id;

    private String name;
    private String description;

    @Column(name = "game_id", nullable = false)
    private UUID gameId;

    public AchievementJpaEntity(UUID id, UUID gameId, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.gameId = gameId;
    }

    public AchievementJpaEntity() {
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

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public UUID getGameId() {
        return gameId;
    }
}