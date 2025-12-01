package kdg.be.team13.bandit_games.acl.adapter.out;

import com.fasterxml.jackson.databind.ObjectMapper;
import kdg.be.team13.bandit_games.acl.adapter.in.messages.ExternalGameRegisteredMessage;
import kdg.be.team13.bandit_games.common.GameRegisteredEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class ExternalEventTranslator {

    private final ObjectMapper mapper;

    private final ApplicationEventPublisher publisher;

    public ExternalEventTranslator(ObjectMapper mapper, ApplicationEventPublisher publisher) {
        this.mapper = mapper;
        this.publisher = publisher;
    }

    public void translate(String body, String routingKey) {

        switch (routingKey) {
            case "game.registered" -> handleGameRegistered(body);
            default -> {
                // TODO: log unhandled events
            }
        }
    }

    private void handleGameRegistered(final String body) {
        try {
             ExternalGameRegisteredMessage event =
                    mapper.readValue(body, ExternalGameRegisteredMessage.class);

            System.out.println("Received GameRegisteredEvent: " + event);

            publisher.publishEvent(event);

        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize GameRegisteredEvent", e);
        }
    }
}
