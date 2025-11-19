package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.requests.SendFriendRequestDto;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.PendingInvitationDto;
import kdg.be.team13.bandit_games.platform.adapter.in.responses.PlayerDto;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.in.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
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

    public PlayerController(SearchPlayersUseCase searchPlayersUseCase, SendFriendRequestUseCase sendFriendRequestUseCase, AcceptFriendRequestUseCase acceptFriendRequestUseCase, GetPendingInvitationsUseCase getPendingInvitationsUseCase, GetFriendsUseCase getFriendsUseCase, RejectFriendRequestUseCase rejectFriendRequestUseCase, RemoveFriendUseCase removeFriendUseCase) {
        this.searchPlayersUseCase = searchPlayersUseCase;
        this.sendFriendRequestUseCase = sendFriendRequestUseCase;
        this.acceptFriendRequestUseCase = acceptFriendRequestUseCase;
        this.getPendingInvitationsUseCase = getPendingInvitationsUseCase;
        this.getFriendsUseCase = getFriendsUseCase;
        this.rejectFriendRequestUseCase = rejectFriendRequestUseCase;
        this.removeFriendUseCase = removeFriendUseCase;
    }

    @GetMapping("/search")
    public List<PlayerDto> searchPlayers(@RequestParam String username) {
        SearchPlayersQuery query = new SearchPlayersQuery(username);

        List<Player> players = searchPlayersUseCase.search(query);

        return players.stream()
                .map(PlayerDto::fromDomain)
                .toList();
    }

    @GetMapping("/{playerId}/friends/invitations")
    public List<PendingInvitationDto> getPendingInvitations(@PathVariable String playerId) {
        GetPendingInvitationsQuery query = new GetPendingInvitationsQuery(playerId);
        List<Player> senders = getPendingInvitationsUseCase.getPendingInvitations(query);

        return senders.stream()
                .map(PendingInvitationDto::fromDomain)
                .toList();
    }

    @GetMapping("/{playerId}/friends")
    public List<PlayerDto> getFriends(@PathVariable String playerId) {
        GetFriendsQuery query = new GetFriendsQuery(playerId);
        List<Player> friends = getFriendsUseCase.getFriends(query);

        return friends.stream()
                .map(PlayerDto::fromDomain)
                .toList();
    }

    @PostMapping("/{senderId}/friends/request")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sendFriendRequest(
            @PathVariable String senderId,
            @RequestBody SendFriendRequestDto dto
    ) {
        SendFriendRequestCommand command = new SendFriendRequestCommand(senderId, dto.targetUsername());
        sendFriendRequestUseCase.sendFriendRequest(command);
    }

    @PostMapping("/{receiverId}/friends/accept/{senderId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void acceptFriendRequest(
            @PathVariable String receiverId,
            @PathVariable String senderId
    ) {
        AcceptFriendRequestCommand command = new AcceptFriendRequestCommand(receiverId, senderId);
        acceptFriendRequestUseCase.acceptFriendRequest(command);
    }

    @PostMapping("/{receiverId}/friends/reject/{senderId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void rejectFriendRequest(@PathVariable String receiverId, @PathVariable String senderId) {
        RejectFriendRequestCommand command = new RejectFriendRequestCommand(receiverId, senderId);
        rejectFriendRequestUseCase.rejectFriendRequest(command);
    }

    @DeleteMapping("/{playerId}/friends/{friendId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeFriend(
            @PathVariable String playerId,
            @PathVariable String friendId
    ) {
        RemoveFriendCommand command = new RemoveFriendCommand(playerId, friendId);
        removeFriendUseCase.removeFriend(command);
    }
}
