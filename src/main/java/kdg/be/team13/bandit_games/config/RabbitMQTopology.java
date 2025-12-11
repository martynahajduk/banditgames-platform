package kdg.be.team13.bandit_games.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQTopology {

    public static final String EXCHANGE_NAME = "gameExchange";

    public static final String CHESS_QUEUE = "platform.chess.queue";
    public static final String TICTACTOE_QUEUE = "platform.tictactoe.queue";

    @Bean
    TopicExchange gameExchange() {
        return ExchangeBuilder
                .topicExchange(EXCHANGE_NAME)
                .durable(true)
                .build();
    }

    // -------------------------
    // QUEUES
    // -------------------------

    @Bean
    Queue chessQueue() {
        return QueueBuilder.durable(CHESS_QUEUE).build();
    }

    @Bean
    Queue ticTacToeQueue() {
        return QueueBuilder.durable(TICTACTOE_QUEUE).build();
    }

    // -------------------------
    // CHESS BINDINGS
    // -------------------------

    @Bean
    Binding bindChessGameRegistered(Queue chessQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(chessQueue)
                .to(gameExchange)
                .with("game.registered");
    }

    @Bean
    Binding bindChessGameCreated(Queue chessQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(chessQueue)
                .to(gameExchange)
                .with("game.created");
    }

    @Bean
    Binding bindChessGameUpdated(Queue chessQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(chessQueue)
                .to(gameExchange)
                .with("game.player.names.updated");
    }

    @Bean
    Binding bindChessGameEnded(Queue chessQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(chessQueue)
                .to(gameExchange)
                .with("game.ended");
    }

    @Bean
    Binding bindChessMoveMade(Queue chessQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(chessQueue)
                .to(gameExchange)
                .with("move.made");
    }

    @Bean
    Binding bindChessAchievement(Queue chessQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(chessQueue)
                .to(gameExchange)
                .with("achievement.acquired");
    }

    // -------------------------
    // TICTACTOE BINDINGS
    // -------------------------

    @Bean
    Binding bindTicTacToeGameCreated(Queue ticTacToeQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(ticTacToeQueue)
                .to(gameExchange)
                .with("tictactoe.game.created");
    }

    @Bean
    Binding bindTicTacToeMoveMade(Queue ticTacToeQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(ticTacToeQueue)
                .to(gameExchange)
                .with("tictactoe.move.made");
    }

    @Bean
    Binding bindTicTacToeGameEnded(Queue ticTacToeQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(ticTacToeQueue)
                .to(gameExchange)
                .with("tictactoe.game.ended");
    }

    @Bean
    Binding bindTicTacToeAchievementAcquired(Queue ticTacToeQueue, TopicExchange gameExchange) {
        return BindingBuilder.bind(ticTacToeQueue)
                .to(gameExchange)
                .with("tictactoe.achievement.acquired");
    }
}
