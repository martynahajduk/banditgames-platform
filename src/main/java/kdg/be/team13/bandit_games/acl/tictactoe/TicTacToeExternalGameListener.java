package kdg.be.team13.bandit_games.acl.tictactoe;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.acl.chess.ChessExternalEventTranslator;
import kdg.be.team13.bandit_games.acl.chess.ChessExternalGameListener;
import kdg.be.team13.bandit_games.config.RabbitMQTopology;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
@Transactional
public class TicTacToeExternalGameListener {
    private static final Logger log = LoggerFactory.getLogger(TicTacToeExternalGameListener.class);
    private final  TicTacToeExternalEventTranslator translator;

    public TicTacToeExternalGameListener(final TicTacToeExternalEventTranslator translator) {
        this.translator = translator;
    }

    @RabbitListener(queues = RabbitMQTopology.TICTACTOE_QUEUE)
    public void onExternalEvent(Message message, @Header(AmqpHeaders.RECEIVED_ROUTING_KEY) String routingKey) {
        log.error("Registered external message!");
        log.error("routing key received : {}", routingKey);

        translator.translate(new String(message.getBody()), routingKey);
    }
}
