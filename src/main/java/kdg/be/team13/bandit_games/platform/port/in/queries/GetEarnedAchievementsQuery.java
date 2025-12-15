package kdg.be.team13.bandit_games.platform.port.in.queries;

import org.springframework.util.Assert;

import java.util.UUID;

public record GetEarnedAchievementsQuery(UUID playerId) {
    public GetEarnedAchievementsQuery(String playerId) {
        this(UUID.fromString(playerId));

        Assert.notNull(playerId, "playerId must not be null");
    }
}
