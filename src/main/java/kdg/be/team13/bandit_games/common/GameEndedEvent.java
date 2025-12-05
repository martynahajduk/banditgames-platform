package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record GameEndedEvent(
        UUID eventId,
        UUID gameId,
        List<UUID> players,
        String winner,
        Integer totalMoves,
        String messageType,
        EventCatalog eventCatalog,
        LocalDateTime eventPit
) implements DomainEvent{

    public GameEndedEvent(String gameId, List<String> players,
                          String winner, Integer totalMoves, String messageType, LocalDateTime eventPit) {
        this(UUID.randomUUID(),
                UUID.fromString(gameId),
                players.stream().map(UUID::fromString).toList(),
                winner,
                totalMoves,
                messageType,
                EventCatalog.GAME_ENDED,
                eventPit);
    }

    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
