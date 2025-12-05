package kdg.be.team13.bandit_games.acl.common;

import kdg.be.team13.bandit_games.common.DomainEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class InternalEventPublisher {

    private final ApplicationEventPublisher applicationEventPublisher;

    public InternalEventPublisher(final ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public void publishEvent(DomainEvent event) {
        applicationEventPublisher.publishEvent(event);
    }
}
