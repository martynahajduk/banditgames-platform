package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.domain.PlayerStats;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetPlayerStatsQuery;

import java.util.List;

public interface GetPlayerStatsUseCase {
    List<PlayerStats> getPlayerStats(GetPlayerStatsQuery query);
}
