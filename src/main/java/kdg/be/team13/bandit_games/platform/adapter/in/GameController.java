package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.requests.AddAchievementRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.requests.CreateGameRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.GameResponse;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.port.in.commands.AcquireAchievementCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.AddFavouriteGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.RemoveFavouriteGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    private final CreateGameUseCase createGame;

    public GameController(GetAllGamesUseCase getAllGamesUseCase, AddFavouriteGamesUseCase addFavouriteGamesUseCase,
                          GetFavouriteGamesUseCase getFavouriteGamesUseCase,
                          RemoveFavouriteGameUseCase removeFavouriteGameUseCase,
                          CreateGameUseCase createGame) {
        this.getAllGamesUseCase = getAllGamesUseCase;
        this.addFavouriteGamesUseCase = addFavouriteGamesUseCase;
        this.getFavouriteGamesUseCase = getFavouriteGamesUseCase;
        this.removeFavouriteGameUseCase = removeFavouriteGameUseCase;
        this.createGame = createGame;
    }

    @PostMapping
    public ResponseEntity<Void> createGame(@RequestBody CreateGameRequest request) {
        final CreateGameCommand command = new CreateGameCommand(
                request.registrationId(),
                request.name(),
                request.description(),
                request.frontendUrl(),
                request.pictureUrl(),
                request.achievements()
        );

        this.createGame.handle(command);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @GetMapping
    public ResponseEntity<List<GameResponse>> listGames() {
        List<Game> games = getAllGamesUseCase.listGames();

        return ResponseEntity.ok().body(games.stream()
                .map(game -> new GameResponse(
                        game.id().uuid(),
                        game.name(),
                        game.description(),
                        game.frontendUrl(),
                        game.imageUrl()
                ))
                .toList());
    }

    @GetMapping("/favourites")
    public ResponseEntity<List<GameResponse>> list(@AuthenticationPrincipal Jwt jwt) {

        UUID playerUuid = UUID.fromString(jwt.getSubject());

        List<Game> games = getFavouriteGamesUseCase.listFavourites(playerUuid);

        return ResponseEntity.ok().body(games.stream()
                .map(game -> new GameResponse(
                        game.id().uuid(),
                        game.name(),
                        game.description(),
                        game.frontendUrl(),
                        game.imageUrl()
                ))
                .toList());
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
