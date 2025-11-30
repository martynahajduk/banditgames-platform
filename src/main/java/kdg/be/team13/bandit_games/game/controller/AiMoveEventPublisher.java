package kdg.be.team13.bandit_games.game.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;



@Component
public class AiMoveEventPublisher
{
    private static final Logger log = LoggerFactory.getLogger(AiMoveEventPublisher.class);
    private final ApplicationEventPublisher springPublisher;

    public AiMoveEventPublisher(ApplicationEventPublisher springPublisher) {
        this.springPublisher = springPublisher;
    }

    public void publish(Object event) {
        log.error("EVENT PUBLISHED = {}", event);

        springPublisher.publishEvent(event);
    }
}
