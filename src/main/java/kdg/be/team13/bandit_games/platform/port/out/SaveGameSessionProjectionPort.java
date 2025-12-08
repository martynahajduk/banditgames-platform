package kdg.be.team13.bandit_games.platform.port.out;

import kdg.be.team13.bandit_games.platform.domain.GameSession;

public interface SaveGameSessionProjectionPort {

    void save(GameSession gameSession);
}
