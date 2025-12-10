package kdg.be.team13.bandit_games.platform.port.in.commands;

import kdg.be.team13.bandit_games.common.EventCatalog;
import org.springframework.util.Assert;
import java.time.LocalDateTime;
import java.util.UUID;

public record UpdateGameSessionEndProjectionCommand(UUID eventId,
                                                    UUID gameSessionId,
                                                    String winner,
                                                    boolean isDraw,
                                                    Integer totalMoves,
                                                    EventCatalog eventCatalog,
                                                    LocalDateTime eventPit) {

    public UpdateGameSessionEndProjectionCommand {
        Assert.notNull(eventCatalog, "eventCatalog must not be null");
        Assert.notNull(eventId, "eventId must not be null");
        Assert.notNull(gameSessionId, "gameSessionId must not be null");
        Assert.notNull(eventPit, "eventPit must not be null");
        Assert.notNull(winner, "winner must not be null");
        Assert.notNull(totalMoves, "totalMoves must not be null");
    }
}
