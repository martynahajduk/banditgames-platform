package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record GameCreatedEvent(
        UUID eventId,
        UUID gameId,
        List<UUID> players,
        LocalDateTime eventPit,
        EventCatalog eventCatalog
)implements DomainEvent{

    public GameCreatedEvent(String gameId, List<String> players, LocalDateTime eventPit) {
        this(UUID.randomUUID(), UUID.fromString(gameId),
                players.stream().map(UUID::fromString).toList(),
                eventPit,
                EventCatalog.GAME_CREATED);
    }

    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
