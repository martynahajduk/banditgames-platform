package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.SendFriendRequestCommand;
import kdg.be.team13.bandit_games.platform.port.in.SendFriendRequestUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Transactional
public class SendFriendRequestUseCaseImpl implements SendFriendRequestUseCase {
    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;

    public SendFriendRequestUseCaseImpl(LoadPlayerPort loadPlayerPort, SavePlayerPort savePlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
    }

    @Override
    public void sendFriendRequest(SendFriendRequestCommand cmd) {
        Player sender = loadPlayerPort.loadPlayer(PlayerId.of(cmd.senderId()))
                .orElseThrow(() -> new IllegalArgumentException("Sender not found"));

        List<Player> targets = loadPlayerPort.loadPlayersByUsername(cmd.targetUsername());

        if (targets.isEmpty()) {

            throw new IllegalArgumentException("Target player not found");
        }
        if (targets.size() > 1) {
            throw new IllegalArgumentException("Multiple players found with that username");
        }

        Player target = targets.getFirst();
        sender.sendFriendRequest(target);
        savePlayerPort.save(target);
    }
}
