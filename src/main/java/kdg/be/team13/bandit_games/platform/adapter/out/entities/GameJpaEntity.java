package kdg.be.team13.bandit_games.platform.adapter.out.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "games")
public class GameJpaEntity {
    @Id
    private UUID id;

    private String name;
    private String description;
    private String frontendUrl;
    private String imageUrl;

    @OneToMany(mappedBy = "game", cascade = {CascadeType.PERSIST, CascadeType.REMOVE}, orphanRemoval = true)
    @JoinColumn(name = "game_id", referencedColumnName = "id")
    private List<AchievementJpaEntity> achievements = new ArrayList<>();

    public GameJpaEntity(UUID id, String name, String description, String frontendUrl, String imageUrl, List<AchievementJpaEntity> achievements) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.frontendUrl = frontendUrl;
        this.imageUrl = imageUrl;
        this.achievements = achievements;
    }

    public GameJpaEntity() {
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

    public String getFrontendUrl() {
        return frontendUrl;
    }

    public void setFrontendUrl(String description) {
        this.frontendUrl = description;
    }

    public List<AchievementJpaEntity> getAchievements() {
        return achievements;
    }

    public void setAchievements(List<AchievementJpaEntity> achievements) {
        this.achievements = achievements;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
