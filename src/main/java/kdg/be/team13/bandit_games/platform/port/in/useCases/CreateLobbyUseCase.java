package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateLobbyCommand;

public interface CreateLobbyUseCase {
    Lobby createLobby(CreateLobbyCommand command);
}