package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;
import java.util.UUID;

public record GameUpdatedEvent(UUID eventId,
                              UUID gameId,
                              EventCatalog eventCatalog,
                              LocalDateTime eventPit) implements DomainEvent {


    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
