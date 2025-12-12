package kdg.be.team13.bandit_games.platform.port.out;

import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoadGamePort {
    Optional<Game> loadById(GameId id);
    List<Game> loadAll();

    Optional<Game> loadEndedGameById(GameId gameId);
    
    Optional<Game> loadGameByAchievementNameAndDescription(String achievementName, String achievementDescription);

    default Optional<Game> loadByIdAnyStatus(GameId gameId) {
        return loadById(gameId)
                .or(() -> loadEndedGameById(gameId));
    }

    List<Game> loadGamesWithAchievementsForPlayer(UUID playerId);
}