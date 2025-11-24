package kdg.be.team13.bandit_games.platform.port.out;

import kdg.be.team13.bandit_games.platform.domain.ExternalReference;
import kdg.be.team13.bandit_games.platform.domain.Player;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoadPlayerPort {
    List<Player> loadPlayersByUsername(String username);
    Optional<Player> loadPlayer(UUID playerId);
    Optional<Player> findByExternal(ExternalReference external);
}
