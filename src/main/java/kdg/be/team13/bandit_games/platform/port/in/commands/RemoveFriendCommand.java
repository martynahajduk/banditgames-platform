package kdg.be.team13.bandit_games.platform.port.in.commands;

import org.springframework.util.Assert;

import java.util.UUID;

public record RemoveFriendCommand(UUID playerId, UUID friendId) {

    public RemoveFriendCommand(final String playerId, final String friendId) {
        this(UUID.fromString(playerId), UUID.fromString(friendId));

        Assert.notNull(playerId, "Player id must not be null");
        Assert.notNull(friendId, "Friend id must not be null");
    }
}

