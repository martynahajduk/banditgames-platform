package kdg.be.team13.bandit_games.common;

import java.sql.Time;
import java.time.LocalDateTime;
import java.util.UUID;

public record MoveMadeEvent(UUID eventId,
                            UUID gameId,
                            UUID player,
                            Integer moveNumber,
                            LocalDateTime moveTime,
                            EventCatalog eventCatalog,
                            LocalDateTime eventPit) implements DomainEvent {

    public MoveMadeEvent(String gameId, String player, Integer moveNumber, LocalDateTime moveTime, LocalDateTime eventPit) {
        this(UUID.randomUUID(), UUID.fromString(gameId), UUID.fromString(player), moveNumber, moveTime,
             EventCatalog.MOVE_MADE, eventPit);
    }

    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
