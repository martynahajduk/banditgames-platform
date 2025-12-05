package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record GameUpdatedEvent(UUID eventId,
                              UUID gameId,
                              List<UUID> players,
                              EventCatalog eventCatalog,
                              LocalDateTime eventPit) implements DomainEvent {

    public GameUpdatedEvent(String gameId, List<String> players,LocalDateTime eventPit) {
        this(UUID.randomUUID(),
                UUID.fromString(gameId),
                players.stream().map(UUID::fromString).toList(),
                EventCatalog.GAME_UPDATED,
                eventPit);
    }

    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
