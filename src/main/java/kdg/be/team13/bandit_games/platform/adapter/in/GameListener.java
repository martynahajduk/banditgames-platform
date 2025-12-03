package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.common.AchievementAcquiredEvent;
import kdg.be.team13.bandit_games.common.GameRegisteredEvent;
import kdg.be.team13.bandit_games.platform.port.in.commands.AcquireAchievementCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.AcquireAchievementUseCase;
import kdg.be.team13.bandit_games.platform.port.in.useCases.CreateGameUseCase;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class GameListener {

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
    public void onAchievementAcquired(final AchievementAcquiredEvent event){
        final AcquireAchievementCommand command = new AcquireAchievementCommand(
                event.eventId(),
                event.eventCatalog(),
                event.gameId(),
                event.playerId(),
                event.playerName(),
                event.name(),
                event.description(),
                event.timestamp()
        );

        this.acquireAchievementUseCase.acquireAchievement(command);
    }
}
