package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.requests.AddAchievementRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.requests.CreateGameRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.GameResponse;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.AddAchievementCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.AddFavouriteGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.RemoveFavouriteGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.*;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateGameCommand;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final CreateGameUseCase createGame;
    private final AddAchievementUseCase addAchievementUseCase;
    private final GetAllGamesUseCase getAllGamesUseCase;
    private final AddFavouriteGamesUseCase addFavouriteGamesUseCase;
    private final GetFavouriteGamesUseCase getFavouriteGamesUseCase;
    private final RemoveFavouriteGameUseCase removeFavouriteGameUseCase;

    public GameController(CreateGameUseCase createGame, AddAchievementUseCase addAchievementUseCase, GetAllGamesUseCase getAllGamesUseCase, AddFavouriteGamesUseCase addFavouriteGamesUseCase, GetFavouriteGamesUseCase getFavouriteGamesUseCase, RemoveFavouriteGameUseCase removeFavouriteGameUseCase) {
        this.createGame = createGame;
        this.addAchievementUseCase = addAchievementUseCase;
        this.getAllGamesUseCase = getAllGamesUseCase;
        this.addFavouriteGamesUseCase = addFavouriteGamesUseCase;
        this.getFavouriteGamesUseCase = getFavouriteGamesUseCase;
        this.removeFavouriteGameUseCase = removeFavouriteGameUseCase;
    }

    @PostMapping
    public void createGame(@RequestBody CreateGameRequest request) {
        createGame.handle(new CreateGameCommand(request.name(), request.description(), request.imageUrl()));
    }

    @GetMapping
    public List<GameResponse> listGames() {
        List<Game> games = getAllGamesUseCase.listGames();

        return games.stream()
                .map(game -> new GameResponse(
                        game.id().uuid(),
                        game.name(),
                        game.description(),
                        game.imageUrl()
                ))
                .toList();
    }

    @PostMapping("/{gameId}/achievements")
    public void addAchievement(
            @PathVariable UUID gameId,
            @RequestBody AddAchievementRequest request
    ) {
        addAchievementUseCase.addAchievement(
                new AddAchievementCommand(
                        gameId,
                        request.name(),
                        request.description()
                )
        );
    }

    @GetMapping("/favourites")
    public List<GameResponse> list(@AuthenticationPrincipal Jwt jwt) {

        UUID playerUuid = UUID.fromString(jwt.getSubject());

        List<Game> games = getFavouriteGamesUseCase.listFavourites(playerUuid);

        return games.stream()
                .map(game -> new GameResponse(
                        game.id().uuid(),
                        game.name(),
                        game.description(),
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
