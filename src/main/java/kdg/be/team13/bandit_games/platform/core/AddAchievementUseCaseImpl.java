package kdg.be.team13.bandit_games.platform.core;


import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Achievement;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.port.in.commands.AddAchievementCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.AddAchievementUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import kdg.be.team13.bandit_games.platform.port.out.SaveGamePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class AddAchievementUseCaseImpl implements AddAchievementUseCase {
    private static final Logger log = LoggerFactory.getLogger(AddAchievementUseCaseImpl.class);

    private final SaveGamePort saveGamePort;
    private final LoadGamePort loadGamePort;

    public AddAchievementUseCaseImpl(SaveGamePort saveGamePort, LoadGamePort loadGamePort) {
        this.saveGamePort = saveGamePort;
        this.loadGamePort = loadGamePort;
    }

    @Override
    public void addAchievement(AddAchievementCommand command) {
        Game game = loadGamePort.loadById(new GameId(command.gameId()))
                .orElseThrow(() -> new IllegalArgumentException("Game not found"));

        Achievement achievement = Achievement.create(command.name(), command.description());


        game.addAchievement(achievement);

        log.info("Added achievement {} to game {}", achievement.id(), game.id());

        saveGamePort.save(game);
    }
}