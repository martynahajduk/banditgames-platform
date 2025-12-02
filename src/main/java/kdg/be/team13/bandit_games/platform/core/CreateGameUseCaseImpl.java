package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.CreateGameUseCase;
import kdg.be.team13.bandit_games.platform.port.out.SaveGamePort;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class CreateGameUseCaseImpl implements CreateGameUseCase {

    private final SaveGamePort saveGamePort;

    public CreateGameUseCaseImpl(SaveGamePort saveGamePort) {
        this.saveGamePort = saveGamePort;
    }

    @Override
    public void handle(CreateGameCommand command) {
        Game game = Game.create(
                GameId.of(command.registrationId()),
                command.name(),
                command.description(),
                command.frontendUrl(),
                command.pictureUrl(),
                command.achievements()
        );
        saveGamePort.save(game);
    }
}
