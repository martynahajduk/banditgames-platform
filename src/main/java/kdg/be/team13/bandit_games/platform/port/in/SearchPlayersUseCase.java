package kdg.be.team13.bandit_games.platform.port.in;

import kdg.be.team13.bandit_games.platform.domain.Player;

import java.util.List;

public interface SearchPlayersUseCase {
    List<Player> search(SearchPlayersQuery query);
}
