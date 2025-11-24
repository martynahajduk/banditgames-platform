package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.requests.SendFriendRequestDto;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.PendingInvitationDto;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.PlayerDto;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.in.commands.AcceptFriendRequestCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.RejectFriendRequestCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.RemoveFriendCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.SendFriendRequestCommand;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetFriendsQuery;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetPendingInvitationsQuery;
import kdg.be.team13.bandit_games.platform.port.in.queries.SearchPlayersQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    public PlayerController(SearchPlayersUseCase searchPlayersUseCase, SendFriendRequestUseCase sendFriendRequestUseCase,
                            AcceptFriendRequestUseCase acceptFriendRequestUseCase, GetPendingInvitationsUseCase getPendingInvitationsUseCase,
                            GetFriendsUseCase getFriendsUseCase, RejectFriendRequestUseCase rejectFriendRequestUseCase,
                            RemoveFriendUseCase removeFriendUseCase) {
        this.searchPlayersUseCase = searchPlayersUseCase;
        this.sendFriendRequestUseCase = sendFriendRequestUseCase;
        this.acceptFriendRequestUseCase = acceptFriendRequestUseCase;
        this.getPendingInvitationsUseCase = getPendingInvitationsUseCase;
        this.getFriendsUseCase = getFriendsUseCase;
        this.rejectFriendRequestUseCase = rejectFriendRequestUseCase;
        this.removeFriendUseCase = removeFriendUseCase;
    }

    @GetMapping("/search")
    public ResponseEntity<List<PlayerDto>> searchPlayers(@RequestParam String username) {
        SearchPlayersQuery query = new SearchPlayersQuery(username);

        List<Player> players = searchPlayersUseCase.search(query);

        return ResponseEntity.ok().body(players.stream()
                .map(PlayerDto::fromDomain)
                .toList());
    }

    @GetMapping("/{playerId}/friends/invitations")
    public ResponseEntity<List<PendingInvitationDto>> getPendingInvitations(@PathVariable String playerId) {
        GetPendingInvitationsQuery query = new GetPendingInvitationsQuery(playerId);
        List<Player> senders = getPendingInvitationsUseCase.getPendingInvitations(query);

        return ResponseEntity.ok().body(senders.stream()
                .map(PendingInvitationDto::fromDomain)
                .toList());
    }

    @GetMapping("/{playerId}/friends")
    public ResponseEntity<List<PlayerDto>> getFriends(@PathVariable String playerId) {
        GetFriendsQuery query = new GetFriendsQuery(playerId);
        List<Player> friends = getFriendsUseCase.getFriends(query);

        return ResponseEntity.ok().body(friends.stream()
                .map(PlayerDto::fromDomain)
                .toList());
    }

    @PostMapping("/{senderId}/friends/request")
    public ResponseEntity<Void> sendFriendRequest(
            @PathVariable String senderId,
            @RequestBody SendFriendRequestDto dto
    ) {
        final SendFriendRequestCommand command = new SendFriendRequestCommand(senderId, dto.targetUsername());
        sendFriendRequestUseCase.sendFriendRequest(command);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{receiverId}/friends/accept/{senderId}")
    public ResponseEntity<Void> acceptFriendRequest(
            @PathVariable String receiverId,
            @PathVariable String senderId
    ) {
        AcceptFriendRequestCommand command = new AcceptFriendRequestCommand(receiverId, senderId);
        acceptFriendRequestUseCase.acceptFriendRequest(command);

        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{receiverId}/friends/reject/{senderId}")
    public ResponseEntity<Void> rejectFriendRequest(@PathVariable String receiverId, @PathVariable String senderId) {
        RejectFriendRequestCommand command = new RejectFriendRequestCommand(receiverId, senderId);
        rejectFriendRequestUseCase.rejectFriendRequest(command);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{playerId}/friends/{friendId}")
    public ResponseEntity<Void> removeFriend(
            @PathVariable String playerId,
            @PathVariable String friendId
    ) {
        RemoveFriendCommand command = new RemoveFriendCommand(playerId, friendId);
        removeFriendUseCase.removeFriend(command);

        return ResponseEntity.noContent().build();
    }

}
