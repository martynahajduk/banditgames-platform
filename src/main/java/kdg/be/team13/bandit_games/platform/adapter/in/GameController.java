package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.requests.AddAchievementRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.GameResponse;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.port.in.commands.AcquireAchievementCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.AddFavouriteGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.RemoveFavouriteGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GetAllGamesUseCase getAllGamesUseCase;
    private final AddFavouriteGamesUseCase addFavouriteGamesUseCase;
    private final GetFavouriteGamesUseCase getFavouriteGamesUseCase;
    private final RemoveFavouriteGameUseCase removeFavouriteGameUseCase;

    public GameController(GetAllGamesUseCase getAllGamesUseCase, AddFavouriteGamesUseCase addFavouriteGamesUseCase, GetFavouriteGamesUseCase getFavouriteGamesUseCase, RemoveFavouriteGameUseCase removeFavouriteGameUseCase) {
        this.getAllGamesUseCase = getAllGamesUseCase;
        this.addFavouriteGamesUseCase = addFavouriteGamesUseCase;
        this.getFavouriteGamesUseCase = getFavouriteGamesUseCase;
        this.removeFavouriteGameUseCase = removeFavouriteGameUseCase;
    }

    @GetMapping
    public List<GameResponse> listGames() {
        List<Game> games = getAllGamesUseCase.listGames();

        return games.stream()
                .map(game -> new GameResponse(
                        game.id().uuid(),
                        game.name(),
                        game.frontendUrl(),
                        game.imageUrl()
                ))
                .toList();
    }

    @GetMapping("/favourites")
    public List<GameResponse> list(@AuthenticationPrincipal Jwt jwt) {

        UUID playerUuid = UUID.fromString(jwt.getSubject());

        List<Game> games = getFavouriteGamesUseCase.listFavourites(playerUuid);

        return games.stream()
                .map(game -> new GameResponse(
                        game.id().uuid(),
                        game.name(),
                        game.frontendUrl(),
                        game.imageUrl()
                ))
                .toList();
    }

    @PostMapping("/favourites/{gameId}")
    public void add(@AuthenticationPrincipal Jwt jwt,
                    @PathVariable UUID gameId) {
        UUID playerId = UUID.fromString(jwt.getSubject());
        addFavouriteGamesUseCase.addFavourite(new AddFavouriteGameCommand(playerId, gameId));
    }

    @DeleteMapping("/favourites/{gameId}")
    public void remove(@AuthenticationPrincipal Jwt jwt,
                       @PathVariable UUID gameId) {
        UUID playerId = UUID.fromString(jwt.getSubject());
        removeFavouriteGameUseCase.removeFavourite(new RemoveFavouriteGameCommand(playerId, gameId));
    }
}
