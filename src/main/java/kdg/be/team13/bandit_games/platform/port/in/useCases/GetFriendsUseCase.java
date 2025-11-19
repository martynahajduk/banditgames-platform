package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetFriendsQuery;

import java.util.List;

public interface GetFriendsUseCase {
    List<Player> getFriends(GetFriendsQuery query);
}
