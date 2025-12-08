package kdg.be.team13.bandit_games.acl.chess;

import kdg.be.team13.bandit_games.acl.chess.messages.ChessExternalMessage;
import kdg.be.team13.bandit_games.config.RabbitMQTopology;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
public class ChessExternalGameListener {

    private static final Logger log = LoggerFactory.getLogger(ChessExternalGameListener.class);
    private final ChessExternalEventTranslator translator;

    public ChessExternalGameListener(final ChessExternalEventTranslator translator) {
        this.translator = translator;
    }

    @RabbitListener(queues = RabbitMQTopology.PLATFORM_QUEUE)
    public void onExternalEvent(Message message, @Header(AmqpHeaders.RECEIVED_ROUTING_KEY) String routingKey) {
        log.error("Registered external message!");
        log.error("routing key received : {}", routingKey);

        translator.translate(new String(message.getBody()), routingKey);
    }
}
