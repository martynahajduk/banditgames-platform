package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.RemoveFriendCommand;
import kdg.be.team13.bandit_games.platform.port.in.RemoveFriendUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.springframework.stereotype.Service;


@Service
@Transactional
public class RemoveFriendUseCaseImpl implements RemoveFriendUseCase {
    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;

    public RemoveFriendUseCaseImpl(LoadPlayerPort loadPlayerPort, SavePlayerPort savePlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
    }

    @Override
    public void removeFriend(RemoveFriendCommand command) {
        PlayerId playerId = PlayerId.of(command.playerId());
        PlayerId friendId = PlayerId.of(command.friendId());

        Player player = loadPlayerPort.loadPlayer(playerId)
                .orElseThrow(() -> new IllegalArgumentException("Player not found: " + command.playerId()));

        Player friend = loadPlayerPort.loadPlayer(friendId)
                .orElseThrow(() -> new IllegalArgumentException("Friend not found: " + command.friendId()));

        if (!player.isFriendsWith(friendId)) {
            throw new IllegalArgumentException("Players are not friends");
        }

        player.removeFriend(friendId);
        friend.removeFriend(playerId);

        savePlayerPort.save(player);
        savePlayerPort.save(friend);
    }
}
