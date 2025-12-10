package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.domain.GameSession;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetGameSessionQuery;

public interface GetGameSessionUseCase {
    GameSession getBy(GetGameSessionQuery query);
}
