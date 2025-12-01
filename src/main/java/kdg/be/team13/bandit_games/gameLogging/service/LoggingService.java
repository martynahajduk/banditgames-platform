package kdg.be.team13.bandit_games.gameLogging.service;

import kdg.be.team13.bandit_games.gameLogging.domain.AIGameplayLogEntry;

import java.io.File;
import java.io.IOException;

public interface LoggingService {
    AIGameplayLogEntry save(final AIGameplayLogEntry entry);
    File exportLogsToParquet() throws IOException;
}
