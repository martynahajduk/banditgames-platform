package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.common.GameRegisteredEvent;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.CreateGameUseCase;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
public class GameListener {

    private final CreateGameUseCase createGameUseCase;

    public GameListener(final CreateGameUseCase createGameUseCase) {
        this.createGameUseCase = createGameUseCase;
    }

    @ApplicationModuleListener
    public void onGameRegistered(GameRegisteredEvent event){
        final CreateGameCommand command = new CreateGameCommand(
                UUID.fromString(event.registrationId()),
                event.frontendUrl(),
                event.pictureUrl(),
                event.achievements()
        );

        this.createGameUseCase.handle(command);

    }
}
