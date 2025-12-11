package kdg.be.team13.bandit_games.platform.adapter.out.repositories;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.GameJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface GameJpaRepository extends JpaRepository<GameJpaEntity, UUID> {

    @Query("SELECT DISTINCT g FROM GameJpaEntity g " +
           "LEFT JOIN FETCH g.achievements a " +
           "WHERE a.name = :achievementName AND a.description = :achievementDescription")
    Optional<GameJpaEntity> findGameByAchievementNameAndDescription(
            @Param("achievementName") String achievementName,
            @Param("achievementDescription") String achievementDescription
    );
}
