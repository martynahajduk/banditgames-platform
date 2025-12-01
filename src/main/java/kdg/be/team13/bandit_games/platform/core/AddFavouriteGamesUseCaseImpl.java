package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.AddFavouriteGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.AddFavouriteGamesUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class AddFavouriteGamesUseCaseImpl implements AddFavouriteGamesUseCase {

    private static final Logger log = LoggerFactory.getLogger(AddFavouriteGamesUseCaseImpl.class);

    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;
    private final LoadGamePort loadGamePort;

    public AddFavouriteGamesUseCaseImpl(LoadPlayerPort loadPlayerPort, SavePlayerPort savePlayerPort, LoadGamePort loadGamePort) {
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
        this.loadGamePort = loadGamePort;
    }


    @Override
    public void addFavourite(AddFavouriteGameCommand command) {
        log.info("Adding Favourite Game");
        GameId gameId = new GameId(command.gameId());
        log.info("Player id: {}", command.playerId());
        log.info("Game Id: {}", gameId);

        Player player = loadPlayerPort.loadPlayer(command.playerId())
                .orElseThrow(() -> new IllegalArgumentException("Player not found"));

        // Ensure game exists
        loadGamePort.loadById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("Game not found"));

        player.addFavouriteGame(gameId);
        savePlayerPort.save(player);
    }
}
