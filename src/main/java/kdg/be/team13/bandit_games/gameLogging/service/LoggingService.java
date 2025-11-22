package kdg.be.team13.bandit_games.gameLogging.service;

import kdg.be.team13.bandit_games.gameLogging.domain.AIGameplayLogEntry;

public interface LoggingService {
    AIGameplayLogEntry save(final AIGameplayLogEntry entry);
}
