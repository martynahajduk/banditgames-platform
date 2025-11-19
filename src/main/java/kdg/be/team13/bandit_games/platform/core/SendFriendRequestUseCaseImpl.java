package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.exceptions.PlayerNotFoundException;
import kdg.be.team13.bandit_games.platform.port.in.commands.SendFriendRequestCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.SendFriendRequestUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@Transactional
public class SendFriendRequestUseCaseImpl implements SendFriendRequestUseCase {
    private static final Logger log = LoggerFactory.getLogger(SendFriendRequestUseCaseImpl.class);
    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;


    public SendFriendRequestUseCaseImpl(final LoadPlayerPort loadPlayerPort, final SavePlayerPort savePlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
    }

    @Override
    public void sendFriendRequest(SendFriendRequestCommand cmd) {
        Player sender = loadPlayerPort.loadPlayer(cmd.senderId())
                .orElseThrow(() -> new PlayerNotFoundException("Sender not found"));

        List<Player> targets = loadPlayerPort.loadPlayersByUsername(cmd.targetUsername());

        if (targets.isEmpty()) {
            throw new PlayerNotFoundException("Target player not found");
        }
        if (targets.size() > 1) {
            throw new IllegalArgumentException("Multiple players found with that username");
        }

        //should the sender also know about all the pending requests that they have sent?
        //maybe we want to show that on the UI as "Sent Invites" section

        Player target = targets.getFirst();
        log.error("target name: {}", target.getName());
        log.error("target username: {}", target.getUsername());
        sender.sendFriendRequest(target);
        savePlayerPort.save(target);
    }
}
