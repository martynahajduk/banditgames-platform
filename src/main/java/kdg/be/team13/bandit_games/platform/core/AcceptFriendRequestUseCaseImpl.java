package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.exceptions.PlayerNotFoundException;
import kdg.be.team13.bandit_games.platform.port.in.commands.AcceptFriendRequestCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.AcceptFriendRequestUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class AcceptFriendRequestUseCaseImpl implements AcceptFriendRequestUseCase {
    private static final Logger log = LoggerFactory.getLogger(AcceptFriendRequestUseCaseImpl.class);
    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;



    public AcceptFriendRequestUseCaseImpl(final LoadPlayerPort loadPlayerPort, final SavePlayerPort savePlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
    }

    @Override
    public void acceptFriendRequest(AcceptFriendRequestCommand cmd) {

        Player receiver = loadPlayerPort.loadPlayer(cmd.receiverId())
                .orElseThrow(() -> new PlayerNotFoundException("Receiver not found"));

        Player sender = loadPlayerPort.loadPlayer(cmd.senderId())
                .orElseThrow(() -> new PlayerNotFoundException("Sender not found"));

        log.error("receiver current pending requests: {}", receiver.getPendingInvitations());
        log.error("sender id: {}", sender.getId().value());

        receiver.acceptFriendRequest(sender.getId().value());

        sender.addFriend(receiver.getId().value());

        savePlayerPort.save(receiver);
        savePlayerPort.save(sender);
    }
}