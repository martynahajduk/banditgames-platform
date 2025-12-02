package kdg.be.team13.bandit_games.platform.adapter.out.repositories;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.EarnedAchievementJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.UUID;

public interface EarnedAchievementJpaRepository extends JpaRepository<EarnedAchievementJpaEntity, UUID> {
    @Query("""
        SELECT ea\s
        FROM EarnedAchievementJpaEntity ea
        JOIN FETCH ea.achievement a
        JOIN FETCH ea.player p
        WHERE a.id = :id AND WHERE p.id = :playerId
   \s""")
    EarnedAchievementJpaEntity findWithAchievementBy(UUID id, UUID playerId);
}
