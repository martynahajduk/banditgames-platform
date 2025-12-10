package kdg.be.team13.bandit_games.platform.port.in.commands;

import kdg.be.team13.bandit_games.common.EventCatalog;
import org.springframework.util.Assert;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record UpdateGameSessionPlayersProjectionCommand(
        UUID eventId, UUID gameSessionId,
        List<String> players, LocalDateTime eventPit,
        EventCatalog eventCatalog) {

    public UpdateGameSessionPlayersProjectionCommand {
        Assert.notNull(eventId, "eventId is null");
        Assert.notNull(gameSessionId, "gameSessionId must not be null");
        Assert.notEmpty(players, "players must not be empty");
        Assert.notNull(eventPit, "eventPit must not be null");
        Assert.notNull(eventCatalog, "eventCatalog must not be null");
    }
}
