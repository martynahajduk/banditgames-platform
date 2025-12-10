package kdg.be.team13.bandit_games.platform.port.in.queries;

import org.springframework.util.Assert;

import java.util.UUID;

public record GetGameSessionQuery(UUID gameSessionId) {

    public GetGameSessionQuery(String gameSessionId) {
        this(UUID.fromString(gameSessionId));
        Assert.notNull(gameSessionId, "gameSessionId must not be null");
    }
}
