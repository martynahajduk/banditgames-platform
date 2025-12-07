package kdg.be.team13.bandit_games.platform.port.in.commands;

import org.springframework.util.Assert;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record SaveGameSessionProjectionCommand(UUID gameId,
                                               List<UUID> players,
                                               LocalDateTime eventPit) {

    public SaveGameSessionProjectionCommand {
        Assert.notNull(gameId, "gameId must not be null");
        Assert.notEmpty(players, "players must not be empty");
        Assert.notNull(eventPit, "eventPit must not be null");
    }
}
