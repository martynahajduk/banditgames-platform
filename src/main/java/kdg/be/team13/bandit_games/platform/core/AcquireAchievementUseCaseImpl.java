package kdg.be.team13.bandit_games.platform.core;


import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.*;
import kdg.be.team13.bandit_games.platform.port.in.commands.AcquireAchievementCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.AcquireAchievementUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SaveGamePort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class AcquireAchievementUseCaseImpl implements AcquireAchievementUseCase {
    private static final Logger log = LoggerFactory.getLogger(AcquireAchievementUseCaseImpl.class);

    private final SaveGamePort saveGamePort;
    private final LoadGamePort loadGamePort;
    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;

    public AcquireAchievementUseCaseImpl(SaveGamePort saveGamePort, LoadGamePort loadGamePort,
                                         LoadPlayerPort loadPlayerPort, SavePlayerPort savePlayerPort) {
        this.saveGamePort = saveGamePort;
        this.loadGamePort = loadGamePort;
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
    }

    @Override
    public void acquireAchievement(AcquireAchievementCommand command) {
        GameId gameId = GameId.of(command.gameId());

        // This handles the race condition where achievements arrive after game ends
        Game game = loadGamePort.loadByIdAnyStatus(gameId)
                .orElseThrow(() -> new IllegalArgumentException("Game not found: " + gameId));

        Player player = loadPlayerPort.loadPlayer(command.playerId())
                .orElseThrow(() -> new IllegalArgumentException("Player not found"));

        Achievement achievement = game.getAchievement(command.name());

        player.acquireAchievement(achievement.id());

        savePlayerPort.saveWithAchievements(player);

        log.info("Achievement '{}' acquired by player {} for game {}",
                command.name(), command.playerId(), gameId);
    }
}