package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.UpdateGameSessionPlayersProjectionCommand;

public interface UpdateGameSessionPlayersProjector {
    void project(UpdateGameSessionPlayersProjectionCommand command);
}
