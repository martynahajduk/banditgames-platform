package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.GetFriendsQuery;
import kdg.be.team13.bandit_games.platform.port.in.GetFriendsUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GetFriendsUseCaseImpl implements GetFriendsUseCase {

    private final LoadPlayerPort loadPlayerPort;

    public GetFriendsUseCaseImpl(LoadPlayerPort loadPlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
    }

    @Override
    public List<Player> getFriends(GetFriendsQuery query) {
        PlayerId playerId = PlayerId.of(query.playerId());
        Player player = loadPlayerPort.loadPlayer(playerId)
                .orElseThrow(() -> new IllegalArgumentException("Player not found: " + query.playerId()));

        List<PlayerId> friendIds = player.getFriends();

        if (friendIds.isEmpty()) {
            return List.of();
        }

        List<Player> friends = new ArrayList<>();
        for (PlayerId friendId : friendIds) {
            loadPlayerPort.loadPlayer(friendId).ifPresent(friends::add);
        }

        return friends;
    }
}