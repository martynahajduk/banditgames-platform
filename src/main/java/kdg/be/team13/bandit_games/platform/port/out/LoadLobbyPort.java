package kdg.be.team13.bandit_games.platform.port.out;

import kdg.be.team13.bandit_games.platform.domain.Lobby;

import java.util.Optional;
import java.util.UUID;

public interface LoadLobbyPort
{
    Optional<Lobby> load(UUID lobbyId);
}
