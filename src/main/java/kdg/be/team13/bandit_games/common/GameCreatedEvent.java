package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record GameCreatedEvent(
        UUID gameId,
        List<UUID> players,
        String status,
        String messageType,
        LocalDateTime eventPit,
        EventCatalog eventCatalog
)implements DomainEvent{

    public GameCreatedEvent(String gameId, List<String> players, String status,
                            String messageType, LocalDateTime eventPit) {
        this(UUID.fromString(gameId),
                players.stream().map(UUID::fromString).toList(),
                status,
                messageType,
                eventPit,
                EventCatalog.GAME_CREATED);
    }

    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
