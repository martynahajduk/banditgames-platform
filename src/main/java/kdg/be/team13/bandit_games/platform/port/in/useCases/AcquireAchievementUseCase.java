package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.AcquireAchievementCommand;

public interface AcquireAchievementUseCase {
    void acquireAchievement(AcquireAchievementCommand command);
}