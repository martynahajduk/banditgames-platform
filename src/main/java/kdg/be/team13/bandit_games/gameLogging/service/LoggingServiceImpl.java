package kdg.be.team13.bandit_games.gameLogging.service;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.gameLogging.domain.AIGameplayLogEntry;
import kdg.be.team13.bandit_games.gameLogging.repository.AIGameplayLogRepository;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class LoggingServiceImpl implements LoggingService {
    private final AIGameplayLogRepository repository;

    public LoggingServiceImpl(final AIGameplayLogRepository repository) {
        this.repository = repository;
    }

    @Override
    public AIGameplayLogEntry save(AIGameplayLogEntry entry) {
        return repository.save(entry);
    }
}
