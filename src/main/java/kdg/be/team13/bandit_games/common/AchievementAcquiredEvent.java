package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;
import java.util.UUID;

public record AchievementAcquiredEvent(
        UUID eventId,
        EventCatalog eventCatalog,
        UUID gameId,
        UUID playerId,
        String playerName,
        String name,
        String description,
        LocalDateTime timestamp
) implements DomainEvent{
    public AchievementAcquiredEvent(String gameId, String playerId, String playerName, String name,
                                    String description, LocalDateTime timestamp) {
        this(UUID.randomUUID(), EventCatalog.ACHIEVEMENT_ACQUIRED, UUID.fromString(gameId), UUID.fromString(playerId), playerName, name, description, timestamp);
    }

    @Override
    public LocalDateTime eventPit() {
        return timestamp;
    }
}
