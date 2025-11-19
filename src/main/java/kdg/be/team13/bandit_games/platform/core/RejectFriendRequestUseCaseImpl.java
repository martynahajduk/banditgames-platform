package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.RejectFriendRequestCommand;
import kdg.be.team13.bandit_games.platform.port.in.RejectFriendRequestUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RejectFriendRequestUseCaseImpl implements RejectFriendRequestUseCase {
    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;

    public RejectFriendRequestUseCaseImpl(LoadPlayerPort loadPlayerPort, SavePlayerPort savePlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
    }

    @Override
    public void rejectFriendRequest(RejectFriendRequestCommand cmd) {
        Player receiver = loadPlayerPort.loadPlayer(PlayerId.of(cmd.receiverId()))
                .orElseThrow(() -> new IllegalArgumentException("Recipient not found"));

        PlayerId senderId = PlayerId.of(cmd.senderId());
        receiver.declineFriendRequest(senderId);
        savePlayerPort.save(receiver);
    }
}
