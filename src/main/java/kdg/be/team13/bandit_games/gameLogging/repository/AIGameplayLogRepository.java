package kdg.be.team13.bandit_games.gameLogging.repository;

import kdg.be.team13.bandit_games.gameLogging.domain.AIGameplayLogEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AIGameplayLogRepository extends JpaRepository<AIGameplayLogEntry, UUID> {
}
