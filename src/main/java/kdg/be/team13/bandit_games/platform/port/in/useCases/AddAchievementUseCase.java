package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.AddAchievementCommand;

public interface AddAchievementUseCase {
    void addAchievement(AddAchievementCommand command);
}