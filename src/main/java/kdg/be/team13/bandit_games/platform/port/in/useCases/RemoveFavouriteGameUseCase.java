package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.RemoveFavouriteGameCommand;

public interface RemoveFavouriteGameUseCase {
    void removeFavourite(RemoveFavouriteGameCommand command);
}
