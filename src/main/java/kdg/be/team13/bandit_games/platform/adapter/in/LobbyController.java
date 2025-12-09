package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.requests.CreateLobbyRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.requests.StartGameRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.LobbyResponse;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.StartGameResponse;
import kdg.be.team13.bandit_games.platform.domain.AiDifficulty;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.MatchType;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.*;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetLobbyQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.CreateLobbyUseCase;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetGameUrlUseCase;
import kdg.be.team13.bandit_games.platform.port.in.useCases.StartGameUseCase;
import kdg.be.team13.bandit_games.platform.port.in.useCases.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;


@RestController
@RequestMapping("/api/lobbies")
public class LobbyController {

    private final CreateLobbyUseCase createLobbyUseCase;
    private final StartGameUseCase startGameUseCase;
    private final AcceptLobbyInvitationUseCase acceptLobbyInvitationUseCase;
    private final RejectLobbyInvitationUseCase rejectLobbyInvitationUseCase;
    private final GetGameUrlUseCase getGameUrlUseCase;
    private final GetLobbyUseCase getLobbyUseCase;

    private static final Logger log = LoggerFactory.getLogger(LobbyController.class);

    public LobbyController(CreateLobbyUseCase createLobbyUseCase,
                           StartGameUseCase startGameUseCase,
                           AcceptLobbyInvitationUseCase acceptLobbyInvitationUseCase,
                           RejectLobbyInvitationUseCase rejectLobbyInvitationUseCase,
                           GetGameUrlUseCase getGameUrlUseCase,
                           GetLobbyUseCase getLobbyUseCase) {
        this.createLobbyUseCase = createLobbyUseCase;
        this.startGameUseCase = startGameUseCase;
        this.acceptLobbyInvitationUseCase = acceptLobbyInvitationUseCase;
        this.rejectLobbyInvitationUseCase = rejectLobbyInvitationUseCase;
        this.getGameUrlUseCase = getGameUrlUseCase;
        this.getLobbyUseCase = getLobbyUseCase;
    }

    @PostMapping
    public LobbyResponse createLobby(
            @AuthenticationPrincipal Jwt principal,  // Keycloak!
            @RequestBody CreateLobbyRequest request) {
        UUID hostId = UUID.fromString(principal.getSubject()); // After adding Keycloak
//        UUID hostId = request.hostId();
        Lobby lobby = createLobbyUseCase.createLobby(new CreateLobbyCommand(hostId, request.gameId()));

        return new LobbyResponse(lobby.id().uuid(), lobby.hostId().value(), lobby.gameId().uuid(), lobby.players().stream().map(PlayerId::value).toList(), lobby.invitedPlayers().stream().map(PlayerId::value).toList(), lobby.status().name());
    }

    @PostMapping("/{lobbyId}/start")
    public ResponseEntity<StartGameResponse> startGame(
            @PathVariable UUID lobbyId,
            @RequestBody StartGameRequest request
    ) {

        final Lobby lobby = startGameUseCase.startGame(
                new StartGameCommand(
                        lobbyId,
                        MatchType.valueOf(request.matchType()),
                        AiDifficulty.valueOf(request.difficulty())
                )
        );

        final String gameUrl = getGameUrlUseCase.getGameUrl(lobby.gameId().uuid());

        return ResponseEntity.ok().body(new StartGameResponse(
                lobby.id().uuid(),
                lobby.hostId().value(),
                lobby.gameId().uuid(),
                lobby.players().stream().map(PlayerId::value).toList(),
                lobby.invitedPlayers().stream().map(PlayerId::value).toList(),
                lobby.status().name(), gameUrl
        ));
    }

    @GetMapping("/{lobbyId}/gameInfo")
    public ResponseEntity<StartGameResponse> getGameStartInfoFromLobby(
            @PathVariable String lobbyId
    ) {

        final GetLobbyQuery query = new GetLobbyQuery(lobbyId);

        final Lobby lobby = getLobbyUseCase.getBy(query);

        final String gameUrl = getGameUrlUseCase.getGameUrl(lobby.gameId().uuid());

        return ResponseEntity.ok().body(new StartGameResponse(
                lobby.id().uuid(),
                lobby.hostId().value(),
                lobby.gameId().uuid(),
                lobby.players().stream().map(PlayerId::value).toList(),
                lobby.invitedPlayers().stream().map(PlayerId::value).toList(),
                lobby.status().name(), gameUrl
        ));
    }


    @DeleteMapping("/{lobbyId}/lobbyInvitations")
    public ResponseEntity<Void> rejectLobbyInvitation(
            @AuthenticationPrincipal Jwt principal,
            @PathVariable String lobbyId) {

        String playerId = principal.getSubject();

        log.info("Player {} rejecting invitation to lobby {}", playerId, lobbyId);

        RejectLobbyInvitationCommand command = new RejectLobbyInvitationCommand(
                lobbyId,
                playerId
        );

        rejectLobbyInvitationUseCase.rejectInvitation(command);

        log.info("Player {} rejected invitation to lobby {}", playerId, lobbyId);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{lobbyId}/joinedPlayers")
    public ResponseEntity<Void> acceptLobbyInvitation(
            @AuthenticationPrincipal Jwt principal,
            @PathVariable String lobbyId) {

        String playerId = principal.getSubject();

        log.info("Player {} accepting invitation to lobby {}", playerId, lobbyId);

        AcceptLobbyInvitationCommand command = new AcceptLobbyInvitationCommand(
                lobbyId,
                playerId
        );

        acceptLobbyInvitationUseCase.acceptInvitation(command);

        log.info("Player {} successfully joined lobby {}", playerId, lobbyId);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }



}
