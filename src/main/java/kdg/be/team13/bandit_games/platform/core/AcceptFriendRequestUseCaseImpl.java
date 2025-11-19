package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.AcceptFriendRequestCommand;
import kdg.be.team13.bandit_games.platform.port.in.AcceptFriendRequestUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class AcceptFriendRequestUseCaseImpl implements AcceptFriendRequestUseCase {
    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;

    public AcceptFriendRequestUseCaseImpl(LoadPlayerPort loadPlayerPort, SavePlayerPort savePlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
    }

    @Override
    public void acceptFriendRequest(AcceptFriendRequestCommand cmd) {
        PlayerId receiverId = PlayerId.of(cmd.receiverId());
        PlayerId senderId = PlayerId.of(cmd.senderId());

        Player receiver = loadPlayerPort.loadPlayer(receiverId)
                .orElseThrow(() -> new IllegalArgumentException("Receiver not found"));

        Player sender = loadPlayerPort.loadPlayer(senderId)
                .orElseThrow(() -> new IllegalArgumentException("Sender not found"));

        receiver.acceptFriendRequest(senderId);

        sender.addFriend(receiverId);

        savePlayerPort.save(receiver);
        savePlayerPort.save(sender);
    }
}