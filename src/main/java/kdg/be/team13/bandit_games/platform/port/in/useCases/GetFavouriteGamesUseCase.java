package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.domain.Game;

import java.util.List;
import java.util.UUID;

public interface GetFavouriteGamesUseCase {
    List<Game> listFavourites(UUID playerId);
}
