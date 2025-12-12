package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Achievement;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetEarnedAchievementsQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetEarnedAchievementsUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.exceptions.PlayerNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class GetEarnedAchievementsUseCaseImpl  implements GetEarnedAchievementsUseCase {

    private final LoadGamePort loadGamePort;

    private final LoadPlayerPort loadPlayerPort;

    public GetEarnedAchievementsUseCaseImpl(final LoadGamePort loadGamePort,
                                            final LoadPlayerPort loadPlayerPort) {
        this.loadGamePort = loadGamePort;
        this.loadPlayerPort = loadPlayerPort;
    }

    @Override
    public List<Achievement> get(GetEarnedAchievementsQuery query) {
        UUID playerUuid = query.playerId();

        Player player = loadPlayerPort.loadPlayer(playerUuid)
                .orElseThrow(() -> new PlayerNotFoundException("Player not found: " + playerUuid));

        return loadGamePort.loadGamesWithAchievementsForPlayer(playerUuid).stream()
                .flatMap(game -> game.achievements().stream())
                .filter(a -> player.getAchievements().containsKey(a.id()))
                .collect(Collectors.toList());
    }
}
