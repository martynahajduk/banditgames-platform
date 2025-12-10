package kdg.be.team13.bandit_games.platform.port.in.commands;

import kdg.be.team13.bandit_games.common.EventCatalog;
import kdg.be.team13.bandit_games.platform.domain.AiDifficulty;
import kdg.be.team13.bandit_games.platform.domain.MatchType;
import org.springframework.util.Assert;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record CreateGameSessionProjectionCommand(UUID eventId, UUID gameId,
                                                 MatchType matchType,
                                                 AiDifficulty aiDifficulty,
                                                 List<String> players,
                                                 LocalDateTime eventPit,
                                                 EventCatalog eventCatalog) {

    public CreateGameSessionProjectionCommand {
        Assert.notNull(eventId, "eventId must not be null");
        Assert.notNull(gameId, "gameSessionId must not be null");
        Assert.notNull(matchType, "matchType must not be null");
        Assert.notEmpty(players, "players must not be empty");
        Assert.notNull(eventPit, "eventPit must not be null");
        Assert.notNull(eventCatalog, "eventCatalog must not be null");
    }
}
