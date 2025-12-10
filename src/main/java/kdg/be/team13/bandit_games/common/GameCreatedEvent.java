package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record GameCreatedEvent(
        UUID eventId,
        UUID gameId,
        String matchType,
        String aiDifficulty,
        List<String> players,
        LocalDateTime eventPit,
        EventCatalog eventCatalog
)implements DomainEvent{

    public GameCreatedEvent(String gameId, String matchType, String aiDifficulty, List<String> players, LocalDateTime eventPit) {
        this(UUID.randomUUID(), UUID.fromString(gameId), matchType,
                aiDifficulty,
                players,
                eventPit,
                EventCatalog.GAME_CREATED);
    }

    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }

}
