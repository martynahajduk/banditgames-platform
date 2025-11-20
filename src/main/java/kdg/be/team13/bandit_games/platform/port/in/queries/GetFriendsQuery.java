package kdg.be.team13.bandit_games.platform.port.in.queries;

import org.springframework.util.Assert;

import java.util.UUID;

public record GetFriendsQuery(UUID playerId) {
    public GetFriendsQuery(final String playerId) {
        this(UUID.fromString(playerId));

        Assert.notNull(playerId, "playerId must not be null");
    }
}