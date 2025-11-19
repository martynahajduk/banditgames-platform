package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.in.SearchPlayersCommand;
import kdg.be.team13.bandit_games.platform.port.in.SearchPlayersUseCase;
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
    public List<Player> search(SearchPlayersCommand cmd) {
        if (cmd.username() == null || cmd.username().isBlank()) {
            return List.of();
        }
        return loadPlayerPort.loadPlayersByUsername(cmd.username());
    }
}
