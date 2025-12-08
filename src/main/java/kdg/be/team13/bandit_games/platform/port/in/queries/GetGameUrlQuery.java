package kdg.be.team13.bandit_games.platform.port.in.queries;

import org.springframework.util.Assert;

import java.util.UUID;

public record GetGameUrlQuery(UUID gameId) {

    public GetGameUrlQuery {
        Assert.notNull(gameId, "gameId must not be null");
    }
}
