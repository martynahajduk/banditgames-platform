package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.in.queries.SearchPlayersQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.SearchPlayersUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class SearchPlayersUseCaseImpl implements SearchPlayersUseCase {
    private final LoadPlayerPort loadPlayerPort;

    public SearchPlayersUseCaseImpl(LoadPlayerPort loadPlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
    }

    @Override
    public List<Player> search(SearchPlayersQuery query) {
        if (query.username() == null || query.username().isBlank()) {
            return List.of();
        }
        return loadPlayerPort.loadPlayersByUsername(query.username());
    }
}
