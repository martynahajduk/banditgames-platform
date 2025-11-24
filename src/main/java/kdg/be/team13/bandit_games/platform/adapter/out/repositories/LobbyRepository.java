package kdg.be.team13.bandit_games.platform.adapter.out.repositories;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.LobbyJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LobbyRepository extends JpaRepository<LobbyJpaEntity, UUID> {
}
