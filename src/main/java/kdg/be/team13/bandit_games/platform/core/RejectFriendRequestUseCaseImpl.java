package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.exceptions.PlayerNotFoundException;
import kdg.be.team13.bandit_games.platform.port.in.commands.RejectFriendRequestCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.RejectFriendRequestUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RejectFriendRequestUseCaseImpl implements RejectFriendRequestUseCase {
    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;

    public RejectFriendRequestUseCaseImpl(final LoadPlayerPort loadPlayerPort, final SavePlayerPort savePlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
    }

    @Override
    public void rejectFriendRequest(RejectFriendRequestCommand cmd) {
        Player receiver = loadPlayerPort.loadPlayer(cmd.receiverId())
                .orElseThrow(() -> new PlayerNotFoundException("Recipient not found"));

        Player sender = loadPlayerPort.loadPlayer(cmd.senderId())
                .orElseThrow(() -> new PlayerNotFoundException("Sender not found"));

        //if we want to keep track of the pending requests for the sender as well
           //remove the receiver id from the sender pending requests and persist the sender

        receiver.declineFriendRequest(sender.getId().value());
        savePlayerPort.save(receiver);
    }
}
