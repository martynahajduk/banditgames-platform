package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.CreateGameSessionProjectionCommand;

public interface SaveGameSessionProjector {

    void project(CreateGameSessionProjectionCommand command);
}
