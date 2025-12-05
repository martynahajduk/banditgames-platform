package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;
import java.util.UUID;

public record GameEndedEvent(
        UUID eventId,
        UUID gameId,
        UUID winner,
        boolean isDraw,
        Integer totalMoves,
        EventCatalog eventCatalog,
        LocalDateTime eventPit
) implements DomainEvent{

    public GameEndedEvent(String gameId, String winner, boolean isDraw, Integer totalMoves, LocalDateTime eventPit) {
        this(UUID.randomUUID(),
                UUID.fromString(gameId),
                UUID.fromString(winner),
                isDraw,
                totalMoves,
                EventCatalog.GAME_ENDED,
                eventPit);
    }

    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
