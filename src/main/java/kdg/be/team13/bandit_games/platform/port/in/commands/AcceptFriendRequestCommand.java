package kdg.be.team13.bandit_games.platform.port.in.commands;

import org.springframework.util.Assert;
import java.util.UUID;

public record AcceptFriendRequestCommand(UUID receiverId, UUID senderId) {
    public AcceptFriendRequestCommand(final String receiverId, final String senderId) {
        this(UUID.fromString(receiverId), UUID.fromString(senderId));

        Assert.notNull(receiverId, "Receiver id cannot be null");
        Assert.notNull(senderId, "Sender id cannot be null");
    }
}
