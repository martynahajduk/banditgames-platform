package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.UpdateGameSessionEndProjectionCommand;

public interface UpdateGameSessionEndProjector {
    void project(UpdateGameSessionEndProjectionCommand command);
}
