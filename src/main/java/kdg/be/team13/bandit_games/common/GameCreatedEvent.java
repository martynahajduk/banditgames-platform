package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;

public record GameCreatedEvent(

)implements DomainEvent{

    @Override
    public LocalDateTime eventPit() {
        return null;
    }
}
