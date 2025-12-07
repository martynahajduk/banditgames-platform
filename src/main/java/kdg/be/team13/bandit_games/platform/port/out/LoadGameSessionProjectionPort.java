package kdg.be.team13.bandit_games.platform.port.out;

import kdg.be.team13.bandit_games.platform.domain.GameSession;

import java.util.Optional;
import java.util.UUID;

public interface LoadGameSessionProjectionPort {

    Optional<GameSession> loadBy(UUID id);
}
