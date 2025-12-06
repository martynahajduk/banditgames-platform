package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record GameStartedEvent(
        LocalDateTime eventPit,
        List<UUID> players,
        String matchType,
        String aiDifficulty
)implements DomainEvent{
    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
