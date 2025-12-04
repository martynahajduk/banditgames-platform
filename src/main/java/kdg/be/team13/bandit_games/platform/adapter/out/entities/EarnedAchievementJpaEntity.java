package kdg.be.team13.bandit_games.platform.adapter.out.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(schema = "kdg_platform", name = "earned_achievements")
public class EarnedAchievementJpaEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "player_id")
    private PlayerJpaEntity player;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "achievement_id")
    private AchievementJpaEntity achievement;

    private LocalDateTime earnedAt;

    protected EarnedAchievementJpaEntity() {}

    public EarnedAchievementJpaEntity(UUID id, PlayerJpaEntity player,
                                      AchievementJpaEntity achievement,
                                      LocalDateTime earnedAt) {
        this.id = id;
        this.player = player;
        this.achievement = achievement;
        this.earnedAt = earnedAt;
    }

    public UUID getId() {
        return id;
    }

    public PlayerJpaEntity getPlayer() {
        return player;
    }

    public AchievementJpaEntity getAchievement() {
        return achievement;
    }

    public LocalDateTime getEarnedAt() {
        return earnedAt;
    }
}
