package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetAllGamesUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class GetAllGamesUseCaseImpl implements GetAllGamesUseCase {
    private static final Logger log = LoggerFactory.getLogger(GetAllGamesUseCaseImpl.class);

    private final LoadGamePort loadGamePort;

    public GetAllGamesUseCaseImpl(LoadGamePort loadGamePort) {
        this.loadGamePort = loadGamePort;
    }


    @Override
    public List<Game> listGames() {
        log.info("Listing all games");
        return loadGamePort.loadAll();
    }
}
