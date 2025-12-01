package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.AddFavouriteGameCommand;

public interface AddFavouriteGamesUseCase {
    void addFavourite(AddFavouriteGameCommand command);
}
