package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.common.*;
import kdg.be.team13.bandit_games.platform.port.in.commands.AcquireAchievementCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.SaveGameSessionProjectionCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.AcquireAchievementUseCase;
import kdg.be.team13.bandit_games.platform.port.in.useCases.CreateGameUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class GameListener {

    private static final Logger log = LoggerFactory.getLogger(GameListener.class);
    private final CreateGameUseCase createGameUseCase;

    private final AcquireAchievementUseCase acquireAchievementUseCase;



    public GameListener(final CreateGameUseCase createGameUseCase,
                        final AcquireAchievementUseCase acquireAchievementUseCase) {
        this.createGameUseCase = createGameUseCase;
        this.acquireAchievementUseCase = acquireAchievementUseCase;
    }

    @ApplicationModuleListener
    public void onGameRegistered(final GameRegisteredEvent event){
        final CreateGameCommand command = new CreateGameCommand(
                event.registrationId(),
                event.name(),
                event.description(),
                event.frontendUrl(),
                event.pictureUrl(),
                event.achievements()
        );

        this.createGameUseCase.handle(command);
    }

    @ApplicationModuleListener
    public void onGameCreated(final GameCreatedEvent event){
        log.error("Received GameCreatedEvent: {}", event);

        final SaveGameSessionProjectionCommand command = new SaveGameSessionProjectionCommand(
                event.gameId(),
                event.players(),
                event.eventPit()
        );





    }

    @ApplicationModuleListener
    public void onGameUpdated(final GameUpdatedEvent event){
        log.error("Received GameUpdatedEvent: {}", event);

    }

    @ApplicationModuleListener
    public void onGameEnded(final GameEndedEvent event){
        log.error("Received GameEndedEvent: {}", event);

    }

    @ApplicationModuleListener
    public void onMoveMade(final MoveMadeEvent event){
        log.error("Received MoveMadeEvent: {}", event);

    }

    @ApplicationModuleListener
    public void onAchievementAcquired(final AchievementAcquiredEvent event){
        final AcquireAchievementCommand command = new AcquireAchievementCommand(
                event.eventId(),
                event.eventCatalog(),
                event.gameId(),
                event.playerId(),
                event.name(),
                event.description(),
                event.timestamp()
        );

        this.acquireAchievementUseCase.acquireAchievement(command);
    }
}
