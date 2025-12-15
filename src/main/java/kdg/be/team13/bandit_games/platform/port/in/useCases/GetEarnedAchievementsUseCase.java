package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.domain.Achievement;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetEarnedAchievementsQuery;

import java.util.List;

public interface GetEarnedAchievementsUseCase {
    List<Achievement> get(GetEarnedAchievementsQuery query);
}
