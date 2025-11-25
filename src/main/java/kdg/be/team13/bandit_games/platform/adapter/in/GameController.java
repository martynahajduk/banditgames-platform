package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.requests.AddAchievementRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.requests.CreateGameRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.GameResponse;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.port.in.commands.AddAchievementCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.AddAchievementUseCase;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.CreateGameUseCase;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetAllGamesUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final CreateGameUseCase createGame;
    private final AddAchievementUseCase addAchievementUseCase;
    private final GetAllGamesUseCase getAllGamesUseCase;

    public GameController(CreateGameUseCase createGame, AddAchievementUseCase addAchievementUseCase, GetAllGamesUseCase getAllGamesUseCase) {
        this.createGame = createGame;
        this.addAchievementUseCase = addAchievementUseCase;
        this.getAllGamesUseCase = getAllGamesUseCase;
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
}
