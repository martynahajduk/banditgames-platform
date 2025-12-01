package kdg.be.team13.bandit_games.acl.adapter.in;

import kdg.be.team13.bandit_games.acl.adapter.in.messages.ExternalGameRegisteredMessage;
import kdg.be.team13.bandit_games.acl.adapter.out.ExternalEventTranslator;
import kdg.be.team13.bandit_games.acl.config.RabbitMQTopology;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
public class ExternalGameListener {

    private final ExternalEventTranslator translator;

    public ExternalGameListener(final ExternalEventTranslator translator) {
        this.translator = translator;
    }

    @RabbitListener(queues = RabbitMQTopology.TEST_QUEUE)
    public void onExternalEvent(String body, @Header("amqp_receivedRoutingKey") String routingKey) {
        translator.translate(body, routingKey);
    }
}
