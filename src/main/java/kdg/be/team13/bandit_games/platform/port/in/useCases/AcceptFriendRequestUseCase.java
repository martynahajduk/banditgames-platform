package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.AcceptFriendRequestCommand;

public interface AcceptFriendRequestUseCase {
    void acceptFriendRequest(AcceptFriendRequestCommand cmd);
}
