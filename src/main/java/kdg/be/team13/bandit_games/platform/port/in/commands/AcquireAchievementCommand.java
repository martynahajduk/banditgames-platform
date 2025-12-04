package kdg.be.team13.bandit_games.platform.port.in.commands;

import kdg.be.team13.bandit_games.common.EventCatalog;
import org.springframework.util.Assert;
import java.time.LocalDateTime;
import java.util.UUID;

public record AcquireAchievementCommand(
        UUID eventId,
        EventCatalog eventCatalog,
        UUID gameId,
        UUID playerId,
        String playerName,
        String name,
        String description,
        LocalDateTime timestamp
) {

    public AcquireAchievementCommand {
        Assert.notNull(eventId, "eventId must not be null");
        Assert.notNull(eventCatalog, "eventCatalog must not be null");
        Assert.notNull(gameId, "gameId must not be null");
        Assert.notNull(playerId, "playerId must not be null");
        Assert.notNull(playerName, "playerName must not be null");
        Assert.notNull(name, "name must not be null");
        Assert.notNull(description, "description must not be null");
        Assert.notNull(timestamp, "timestamp must not be null");
    }
}