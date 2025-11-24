package kdg.be.team13.bandit_games.platform.port.out;

import kdg.be.team13.bandit_games.platform.domain.Lobby;

public interface SaveLobbyPort {
    void save(Lobby lobby);
}