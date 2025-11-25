package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetFavouriteGamesUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class GetFavouriteGamesUseCaseImpl implements GetFavouriteGamesUseCase {
    private static final Logger log = LoggerFactory.getLogger(GetFavouriteGamesUseCaseImpl.class);
    private final LoadPlayerPort loadPlayerPort;
    private final LoadGamePort loadGamePort;

    public GetFavouriteGamesUseCaseImpl(LoadPlayerPort loadPlayerPort, LoadGamePort loadGamePort) {
        this.loadPlayerPort = loadPlayerPort;
        this.loadGamePort = loadGamePort;
    }


    @Override
    public List<Game> listFavourites(UUID playerId) {
        log.info("Calling listFavourites for playerId={}", playerId);
        Player player = loadPlayerPort.loadPlayer(playerId)
                .orElseThrow(() -> new IllegalArgumentException("Player not found"));

        List<GameId> favGameIds = player.getFavouriteGames();

        return favGameIds.stream()
                .map(id -> loadGamePort.loadById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Game not found: " + id.uuid()))
                )
                .toList();
    }
}
