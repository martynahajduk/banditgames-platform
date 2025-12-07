package kdg.be.team13.bandit_games.platform.adapter.out.repositories;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.GameSessionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GameSessionJpaRepository extends JpaRepository<GameSessionJpaEntity, UUID> {
}
