package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.requests.InviteToLobbyRequest;
import kdg.be.team13.bandit_games.platform.adapter.in.requests.SendFriendRequestDto;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.LobbyResponse;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.PendingInvitationDto;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.PlayerDto;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.*;
import kdg.be.team13.bandit_games.platform.port.in.dto.LobbyInvitationDto;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetFriendsQuery;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetMyLobbyInvitationsQuery;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetPendingInvitationsQuery;
import kdg.be.team13.bandit_games.platform.port.in.queries.SearchPlayersQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    private static final Logger log = LoggerFactory.getLogger(PlayerController.class);

    private final SearchPlayersUseCase searchPlayersUseCase;
    private final SendFriendRequestUseCase sendFriendRequestUseCase;
    private final AcceptFriendRequestUseCase acceptFriendRequestUseCase;
    private final GetPendingInvitationsUseCase getPendingInvitationsUseCase;
    private final GetFriendsUseCase getFriendsUseCase;
    private final RejectFriendRequestUseCase rejectFriendRequestUseCase;
    private final RemoveFriendUseCase removeFriendUseCase;
    private final RegisterUserUseCase registerUserUseCase;
    private final GetMyLobbyInvitationsUseCase getMyLobbyInvitationsUseCase;
    private final InvitePlayerToLobbyUseCase invitePlayerToLobbyUseCase;

    public PlayerController(SearchPlayersUseCase searchPlayersUseCase, SendFriendRequestUseCase sendFriendRequestUseCase, AcceptFriendRequestUseCase acceptFriendRequestUseCase,
                            GetPendingInvitationsUseCase getPendingInvitationsUseCase, GetFriendsUseCase getFriendsUseCase,
                            RejectFriendRequestUseCase rejectFriendRequestUseCase,
                            RemoveFriendUseCase removeFriendUseCase, RegisterUserUseCase registerUserUseCase,
                            GetMyLobbyInvitationsUseCase getMyLobbyInvitationsUseCase,
                            InvitePlayerToLobbyUseCase invitePlayerToLobbyUseCase) {
        this.searchPlayersUseCase = searchPlayersUseCase;
        this.sendFriendRequestUseCase = sendFriendRequestUseCase;
        this.acceptFriendRequestUseCase = acceptFriendRequestUseCase;
        this.getPendingInvitationsUseCase = getPendingInvitationsUseCase;
        this.getFriendsUseCase = getFriendsUseCase;
        this.rejectFriendRequestUseCase = rejectFriendRequestUseCase;
        this.removeFriendUseCase = removeFriendUseCase;
        this.registerUserUseCase = registerUserUseCase;
        this.getMyLobbyInvitationsUseCase = getMyLobbyInvitationsUseCase;
        this.invitePlayerToLobbyUseCase = invitePlayerToLobbyUseCase;
    }

    private UUID playerIdFromJwt(Jwt jwt) {
        return UUID.fromString(jwt.getSubject());
    }

    @PostMapping
    public ResponseEntity<Void> register(@AuthenticationPrincipal Jwt jwt){
        final RegisterUserCommand command = new RegisterUserCommand(UUID.fromString(jwt.getSubject()),
                jwt.getClaimAsString("given_name"),
                jwt.getClaimAsString("family_name"),
                jwt.getClaimAsString("email")
        ) ;

        this.registerUserUseCase.register(command);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<PlayerDto>> searchPlayers(@RequestParam String username, @AuthenticationPrincipal Jwt jwt) {
        SearchPlayersQuery query = new SearchPlayersQuery(username);

        List<Player> players = searchPlayersUseCase.search(query);

        return ResponseEntity.ok().body(players.stream()
                .map(PlayerDto::fromDomain)
                .toList());
    }

    @GetMapping("/friends/invitations")
//    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<List<PendingInvitationDto>> getPendingInvitations(@AuthenticationPrincipal Jwt jwt) {
        UUID playerId = playerIdFromJwt(jwt);
        GetPendingInvitationsQuery query = new GetPendingInvitationsQuery(playerId);
        List<Player> senders = getPendingInvitationsUseCase.getPendingInvitations(query);

        return ResponseEntity.ok().body(senders.stream()
                .map(PendingInvitationDto::fromDomain)
                .toList());
    }

    @GetMapping("/friends")
//    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<List<PlayerDto>> getFriends(@AuthenticationPrincipal Jwt jwt) {
        UUID playerId = playerIdFromJwt(jwt);
        GetFriendsQuery query = new GetFriendsQuery(playerId);
        List<Player> friends = getFriendsUseCase.getFriends(query);

        return ResponseEntity.ok().body(friends.stream()
                .map(PlayerDto::fromDomain)
                .toList());
    }

    @PostMapping("/friends/request")
//    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<Void> sendFriendRequest(
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody SendFriendRequestDto dto
    ) {
        UUID senderId = playerIdFromJwt(jwt);

        final SendFriendRequestCommand command = new SendFriendRequestCommand(senderId, dto.targetUsername());
        sendFriendRequestUseCase.sendFriendRequest(command);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/friends/accept/{senderId}")
//    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<Void> acceptFriendRequest(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable String senderId
    ) {
        UUID receiverId = playerIdFromJwt(jwt);

        AcceptFriendRequestCommand command = new AcceptFriendRequestCommand(String.valueOf(receiverId), senderId);
        acceptFriendRequestUseCase.acceptFriendRequest(command);

        return ResponseEntity.ok().build();
    }

    @PatchMapping("/friends/reject/{senderId}")
//    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<Void> rejectFriendRequest(@AuthenticationPrincipal Jwt jwt, @PathVariable String senderId) {
        UUID receiverId = playerIdFromJwt(jwt);

        RejectFriendRequestCommand command = new RejectFriendRequestCommand(String.valueOf(receiverId), senderId);
        rejectFriendRequestUseCase.rejectFriendRequest(command);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/friends/{friendId}")
//    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<Void> removeFriend(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable String friendId
    ) {
        UUID playerId = playerIdFromJwt(jwt);
        RemoveFriendCommand command = new RemoveFriendCommand(String.valueOf(playerId), friendId);
        removeFriendUseCase.removeFriend(command);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/lobby-invitations")
    public ResponseEntity<List<LobbyInvitationDto>> getMyLobbyInvitations(
            @AuthenticationPrincipal Jwt jwt) {

        UUID playerId = UUID.fromString(jwt.getSubject());

        GetMyLobbyInvitationsQuery query = new GetMyLobbyInvitationsQuery(playerId);
        List<LobbyInvitationDto> invitations =
                getMyLobbyInvitationsUseCase.getMyLobbyInvitations(query);

        return ResponseEntity.ok(invitations);
    }

    @PostMapping("/{friendId}/lobbyInvitations")
    public ResponseEntity<Void> invitePlayerToLobby(
            @AuthenticationPrincipal Jwt principal,
            @PathVariable String friendId,
            @RequestBody InviteToLobbyRequest request) {

        String hostId = principal.getSubject();

        log.info("Host {} inviting player {} to lobby {}", hostId, friendId, request.lobbyId());

        InvitePlayerToLobbyCommand command = new InvitePlayerToLobbyCommand(
                request.lobbyId(),
                hostId,
                friendId
        );

        invitePlayerToLobbyUseCase.invitePlayer(command);

        log.info("Successfully invited player {} to lobby {}", friendId, request.lobbyId());

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
