package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.in.commands.RemoveFavouriteGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.RemoveFavouriteGameUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RemoveFavouriteGameUseCaseImpl implements RemoveFavouriteGameUseCase {
    private static final Logger log = LoggerFactory.getLogger(RemoveFavouriteGameUseCaseImpl.class);

    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;
    private final LoadGamePort loadGamePort;

    public RemoveFavouriteGameUseCaseImpl(LoadPlayerPort loadPlayerPort, SavePlayerPort savePlayerPort, LoadGamePort loadGamePort) {
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
        this.loadGamePort = loadGamePort;
    }

    @Override
    public void removeFavourite(RemoveFavouriteGameCommand command) {
        log.info("removeFavourite");
        Player player = loadPlayerPort.loadPlayer(command.playerId())
                .orElseThrow(() -> new IllegalArgumentException("Player not found"));

        GameId gameId = new GameId(command.gameId());

        // Ensure game exists
        loadGamePort.loadById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("Game not found"));

        player.removeFavouriteGame(gameId);
        savePlayerPort.save(player);
    }
}
