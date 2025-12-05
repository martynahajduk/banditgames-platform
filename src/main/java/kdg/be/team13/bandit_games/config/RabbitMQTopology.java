package kdg.be.team13.bandit_games.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQTopology {

    public static final String EXCHANGE_NAME = "gameExchange";

    public static final String PLATFORM_QUEUE = "platform.game.queue";

    @Bean
    TopicExchange gameExchange() {
        return ExchangeBuilder
                .topicExchange(EXCHANGE_NAME)
                .durable(true)
                .build();
    }

    @Bean
    Queue platformQueue() {
        return QueueBuilder.durable(PLATFORM_QUEUE)
                .build();
    }

    @Bean
    Binding bindExternalMessagesToExchange(Queue platformQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(platformQueue)
                .to(gameExchange)
                .with("#");
    }
}
