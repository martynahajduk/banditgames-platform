package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.requests.CreateLobbyRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.LobbyResponse;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateLobbyCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.CreateLobbyUseCase;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/lobbies")
public class LobbyController {

    private final CreateLobbyUseCase createLobbyUseCase;

    public LobbyController(CreateLobbyUseCase createLobbyUseCase) {
        this.createLobbyUseCase = createLobbyUseCase;
    }

    @PostMapping
    public LobbyResponse createLobby(
//            @AuthenticationPrincipal Jwt principal,  // Keycloak!
            @RequestBody CreateLobbyRequest request
    ) {
//        UUID hostId = UUID.fromString(principal.getSubject()); // After adding Keycloak
        UUID hostId = request.hostId();
        Lobby lobby = createLobbyUseCase.createLobby(
                new CreateLobbyCommand(hostId, request.gameId())
        );

        return new LobbyResponse(
                lobby.id().uuid(),
                lobby.hostId().value(),
                lobby.gameId().uuid(),
                lobby.players().stream()
                        .map(PlayerId::value)
                        .toList(),
                lobby.invitedPlayers().stream()
                        .map(PlayerId::value)
                        .toList(),
                lobby.status().name()
        );
    }
}
