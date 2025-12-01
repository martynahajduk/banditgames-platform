package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.CreateGameUseCase;
import kdg.be.team13.bandit_games.platform.port.out.SaveGamePort;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
@Transactional
public class CreateGameUseCaseImpl implements CreateGameUseCase {
    private static final Logger log = LoggerFactory.getLogger(CreateGameUseCaseImpl.class);

    private final SaveGamePort saveGamePort;

    public CreateGameUseCaseImpl(SaveGamePort saveGamePort) {
        this.saveGamePort = saveGamePort;
    }

    @Override
    public void handle(CreateGameCommand command) {
        Game game = new Game(
                GameId.of(command.registrationId()),
                command.frontendUrl(),
                command.pictureUrl(),
                command.achievements().stream().map(Ac)
        );
        saveGamePort.save(game);
    }
}
