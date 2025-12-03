
package kdg.be.team13.bandit_games.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class RabbitMQTopology {

    public static final String EXCHANGE_NAME = "gameExchange";
    public static final String TEST_QUEUE = "test.queue";

    private static final String[] ROUTING_KEYS = {
            "game.registered",
            "game.player.names.updated",
            "game.created",
            "game.ended",
            "achievement.acquired",
            "move.made"
    };

    @Bean
    TopicExchange gameExchange() {
        return ExchangeBuilder
                .topicExchange(EXCHANGE_NAME)
                .durable(true)
                .build();
    }

    @Bean
    Queue testQueue() {
        return QueueBuilder.durable(TEST_QUEUE).build();
    }

    @Bean
    List<Binding> bindExternalMessages(Queue testQueue, TopicExchange gameExchange) {
        return Arrays.stream(ROUTING_KEYS)
                .map(routingKey -> BindingBuilder.bind(testQueue).to(gameExchange).with(routingKey))
                .collect(Collectors.toList());
    }
}
