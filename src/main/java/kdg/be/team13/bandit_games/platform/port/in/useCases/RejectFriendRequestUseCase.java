package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.RejectFriendRequestCommand;

public interface RejectFriendRequestUseCase {
    void rejectFriendRequest(RejectFriendRequestCommand command);
}
