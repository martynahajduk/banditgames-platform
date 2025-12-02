package kdg.be.team13.bandit_games.acl.chess.adapter.in;

import kdg.be.team13.bandit_games.acl.chess.adapter.out.ExternalEventTranslator;
import kdg.be.team13.bandit_games.config.RabbitMQTopology;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
public class ExternalGameListener {

    private static final Logger log = LoggerFactory.getLogger(ExternalGameListener.class);
    private final ExternalEventTranslator translator;



    public ExternalGameListener(final ExternalEventTranslator translator) {
        this.translator = translator;
    }

    @RabbitListener(queues = RabbitMQTopology.TEST_QUEUE)
    public void onExternalEvent(String body, @Header("amqp_receivedRoutingKey") String routingKey) {
        log.error("Registered external message!");
        translator.translate(body, routingKey);
    }
}
