package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.requests.CreateLobbyRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.requests.StartGameRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.LobbyResponse;
import kdg.be.team13.bandit_games.platform.domain.AiDifficulty;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.MatchType;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateLobbyCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.StartGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.CreateLobbyUseCase;
import kdg.be.team13.bandit_games.platform.port.in.useCases.StartGameUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/lobbies")
public class LobbyController {

    private final CreateLobbyUseCase createLobbyUseCase;
    private final StartGameUseCase startGameUseCase;


    public LobbyController(CreateLobbyUseCase createLobbyUseCase, StartGameUseCase startGameUseCase) {
        this.createLobbyUseCase = createLobbyUseCase;
        this.startGameUseCase = startGameUseCase;
    }

    @PostMapping
    public LobbyResponse createLobby(
//            @AuthenticationPrincipal Jwt principal,  // Keycloak!
            @RequestBody CreateLobbyRequest request) {
//        UUID hostId = UUID.fromString(principal.getSubject()); // After adding Keycloak
        UUID hostId = request.hostId();
        Lobby lobby = createLobbyUseCase.createLobby(new CreateLobbyCommand(hostId, request.gameId()));

        return new LobbyResponse(lobby.id().uuid(), lobby.hostId().value(), lobby.gameId().uuid(), lobby.players().stream().map(PlayerId::value).toList(), lobby.invitedPlayers().stream().map(PlayerId::value).toList(), lobby.status().name());
    }

    @PostMapping("/{lobbyId}/start")
    public void startGame(@PathVariable UUID lobbyId, @RequestBody StartGameRequest request) {
        startGameUseCase.startGame(new StartGameCommand(lobbyId,
                MatchType.valueOf(request.matchType()),
                AiDifficulty.valueOf(request.difficulty())
        ));
    }
}
