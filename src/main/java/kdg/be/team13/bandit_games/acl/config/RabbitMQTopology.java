package kdg.be.team13.bandit_games.acl.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQTopology {

    public static final String EXCHANGE_NAME = "gameExchange";
    public static final String TEST_QUEUE = "test.queue";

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


    // Bindings
    @Bean
    Binding bindGameRegisteredToExchange(TopicExchange gameExchange) {
        return BindingBuilder.bind(testQueue())
                .to(gameExchange)
                .with("#");
    }
}
