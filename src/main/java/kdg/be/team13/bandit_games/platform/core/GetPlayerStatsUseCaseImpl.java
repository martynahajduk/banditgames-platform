package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerStats;
import kdg.be.team13.bandit_games.platform.exceptions.PlayerNotFoundException;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetPlayerStatsQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetPlayerStatsUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Transactional
@Service
public class GetPlayerStatsUseCaseImpl implements GetPlayerStatsUseCase {

    private final LoadPlayerPort loadPlayerPort;

    public GetPlayerStatsUseCaseImpl(final LoadPlayerPort loadPlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
    }

    @Override
    public List<PlayerStats> getPlayerStats(GetPlayerStatsQuery query) {
        final Player player = loadPlayerPort.loadPlayer(query.playerId()).orElseThrow(
                () -> new PlayerNotFoundException("Player with id: " + query.playerId() + " not found!")
        );

        return player.getStats();
    }
}
