package kdg.be.team13.bandit_games.platform.port.out;

import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;

import java.util.List;
import java.util.Optional;

public interface LoadPlayerPort {
    List<Player> loadPlayersByUsername(String username);
    Optional<Player> loadPlayer(PlayerId playerId);
}
