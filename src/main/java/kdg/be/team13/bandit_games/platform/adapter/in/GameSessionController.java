package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.responses.StartGameRedirectionResponse;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.StartGameResponse;
import kdg.be.team13.bandit_games.platform.domain.GameSession;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetGameSessionQuery;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetLobbyQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetGameSessionUseCase;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetGameUrlUseCase;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetLobbyUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gameSessions")
public class GameSessionController {

    private final GetGameSessionUseCase getGameSessionUseCase;

    private final GetGameUrlUseCase getGameUrlUseCase;

    private final GetLobbyUseCase getLobbyUseCase;


    public GameSessionController(final GetGameSessionUseCase getGameSessionUseCase,
                                 final GetGameUrlUseCase getGameUrlUseCase,
                                 final GetLobbyUseCase getLobbyUseCase) {
        this.getGameSessionUseCase = getGameSessionUseCase;
        this.getGameUrlUseCase = getGameUrlUseCase;
        this.getLobbyUseCase = getLobbyUseCase;
    }

    @GetMapping("/{lobbyId}")
    public ResponseEntity<StartGameRedirectionResponse> getGameStartInfoFromLobby(
            @PathVariable String lobbyId
    ) {

        final GetGameSessionQuery query = new GetGameSessionQuery(lobbyId);

        final GameSession gameSession = getGameSessionUseCase.getBy(query);

        final Lobby lobby = getLobbyUseCase.getLobby(new GetLobbyQuery(lobbyId));

        final String gameUrl = getGameUrlUseCase.getGameUrl(lobby.gameId().uuid());

        if(gameSession==null){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok().body(new StartGameRedirectionResponse(
                    gameSession.id().id(),
                    gameSession.getPlayers(), gameUrl
            ));
        }
    }
}
