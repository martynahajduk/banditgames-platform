package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.common.*;
import kdg.be.team13.bandit_games.platform.domain.AiDifficulty;
import kdg.be.team13.bandit_games.platform.domain.MatchType;
import kdg.be.team13.bandit_games.platform.port.in.commands.*;
import kdg.be.team13.bandit_games.platform.port.in.useCases.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class GameListener {

    private static final Logger log = LoggerFactory.getLogger(GameListener.class);
    private final CreateGameUseCase createGameUseCase;

    private final AcquireAchievementUseCase acquireAchievementUseCase;

    private final SaveGameSessionProjector saveGameSessionProjector;

    private final UpdateGameSessionPlayersProjector updateGameSessionPlayersProjector;

    private final UpdateGameSessionEndProjector updateGameSessionEndProjector;



    public GameListener(final CreateGameUseCase createGameUseCase,
                        final AcquireAchievementUseCase acquireAchievementUseCase,
                        final SaveGameSessionProjector saveGameSessionProjector,
                        final UpdateGameSessionPlayersProjector updateGameSessionPlayersProjector,
                        final UpdateGameSessionEndProjector updateGameSessionEndProjector) {
        this.createGameUseCase = createGameUseCase;
        this.acquireAchievementUseCase = acquireAchievementUseCase;
        this.saveGameSessionProjector = saveGameSessionProjector;
        this.updateGameSessionPlayersProjector = updateGameSessionPlayersProjector;
        this.updateGameSessionEndProjector = updateGameSessionEndProjector;
    }

    @ApplicationModuleListener
    public void onGameRegistered(final GameRegisteredEvent event){
        log.error("Received GameRegisteredEvent: {}", event);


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
    public void onGameCreated(final GameCreatedEvent event) {

        log.error("Received GameCreatedEvent: {}", event);

        AiDifficulty ai = AiDifficulty.safeParse(event.aiDifficulty());

        CreateGameSessionProjectionCommand command =
                new CreateGameSessionProjectionCommand(
                        event.eventId(),
                        event.gameId(),
                        MatchType.valueOf(event.matchType()),
                        ai,
                        event.players(),
                        event.eventPit(),
                        event.eventCatalog()
                );

        saveGameSessionProjector.project(command);
    }

    @ApplicationModuleListener
    public void onGameUpdated(final GameUpdatedEvent event){
        log.error("Received GameUpdatedEvent: {}", event);

        final UpdateGameSessionPlayersProjectionCommand command = new UpdateGameSessionPlayersProjectionCommand(
                event.eventId(),
                event.gameId(),
                event.players(),
                event.eventPit(),
                event.eventCatalog()
        );

        this.updateGameSessionPlayersProjector.project(command);

    }

    @ApplicationModuleListener
    public void onGameEnded(final GameEndedEvent event){
        log.error("Received GameEndedEvent: {}", event);

        final UpdateGameSessionEndProjectionCommand command = new UpdateGameSessionEndProjectionCommand(
                event.eventId(),
                event.gameId(),
                event.winner(),
                event.isDraw(),
                event.totalMoves(),
                event.eventCatalog(),
                event.eventPit()
        );

        this.updateGameSessionEndProjector.project(command);
    }

    @ApplicationModuleListener
    public void onMoveMade(final MoveMadeEvent event){
        log.error("Received MoveMadeEvent: {}", event);

    }

    @ApplicationModuleListener
    public void onAchievementAcquired(final AchievementAcquiredEvent event){
        /*final AcquireAchievementCommand command = new AcquireAchievementCommand(
                event.eventId(),
                event.eventCatalog(),
                event.gameId(),
                event.playerId(),
                event.name(),
                event.description(),
                event.timestamp()
        );

        this.acquireAchievementUseCase.acquireAchievement(command);*/
    }
}
