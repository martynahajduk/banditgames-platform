package kdg.be.team13.bandit_games.platform.port.in.commands;

import org.springframework.util.Assert;

import java.util.UUID;

public record SendFriendRequestCommand(UUID senderId, String targetUsername) {
    public SendFriendRequestCommand(String senderId, String targetUsername) {
        this(UUID.fromString(senderId), targetUsername);

        Assert.notNull(senderId, "sender id cannot be null");
        Assert.notNull(targetUsername, "target username cannot be null");
    }
}