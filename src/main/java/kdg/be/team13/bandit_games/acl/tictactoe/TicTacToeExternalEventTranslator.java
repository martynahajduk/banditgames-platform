package kdg.be.team13.bandit_games.acl.tictactoe;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import kdg.be.team13.bandit_games.acl.common.InternalEventPublisher;
import kdg.be.team13.bandit_games.acl.tictactoe.messages.*;
import kdg.be.team13.bandit_games.common.GameCreatedEvent;
import kdg.be.team13.bandit_games.common.AchievementAcquiredEvent;
import kdg.be.team13.bandit_games.common.GameEndedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TicTacToeExternalEventTranslator {

    private static final Logger log = LoggerFactory.getLogger(TicTacToeExternalEventTranslator.class);

    private final InternalEventPublisher publisher;

    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    public TicTacToeExternalEventTranslator(final InternalEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void translate(String rawJson, String routingKey) {
        try {
            TicTacToeExternalMessage message = switch (routingKey) {
                case "tictactoe.game.created" -> mapper.readValue(rawJson, TicTacToeExternalGameCreatedMessage.class);
                case "tictactoe.achievement.acquired" -> mapper.readValue(rawJson, TicTacToeExternalAchievementAcquiredMessage.class);
                case "tictactoe.game.ended" -> mapper.readValue(rawJson, TicTacToeExternalGameEndedMessage.class);
                default -> throw new IllegalArgumentException("Unknown routing key: " + routingKey);
            };

            routeToHandler(message, routingKey);

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse inbound RabbitMQ message", e);
        }
    }

    private void routeToHandler(TicTacToeExternalMessage body, String routingKey) {
        switch (routingKey) {
            case "tictactoe.game.created" -> handleGameCreated((TicTacToeExternalGameCreatedMessage) body);
            case "tictactoe.achievement.acquired" -> handleAchievementAcquired((TicTacToeExternalAchievementAcquiredMessage) body);
            case "tictactoe.game.ended" -> handleGameEnded((TicTacToeExternalGameEndedMessage) body);
            default -> throw new IllegalArgumentException("Unhandled routing key: " + routingKey);
        }
    }

    private void handleGameCreated(final TicTacToeExternalGameCreatedMessage body) {
        log.info("Received TicTacToe GameCreatedEvent: {}", body);

        GameCreatedEvent internal = new GameCreatedEvent(
                body.gameSessionId(),
                body.matchType(),
                body.aiDifficulty(),
                body.players(),
                body.timestamp().toLocalDateTime()
        );

        publisher.publishEvent(internal);
    }

    private void handleAchievementAcquired(final TicTacToeExternalAchievementAcquiredMessage body) {
        log.info("Received TicTacToe AchievementAcquiredEvent: {}", body);

        AchievementAcquiredEvent internal = new AchievementAcquiredEvent(
                body.gameSessionId(),
                body.playerId(),
                body.name(),
                body.description(),
                body.timestamp().toLocalDateTime()
        );

        publisher.publishEvent(internal);
    }

    private void handleGameEnded(final TicTacToeExternalGameEndedMessage body) {
        log.info("Received TicTacToe GameEndedEvent: {}", body);

        boolean isDraw = "DRAW".equalsIgnoreCase(body.result()) || body.winner() == null;

        String winnerPlayerId = isDraw ? null : body.winnerId();

        GameEndedEvent internal = new GameEndedEvent(
                body.gameId(),
                winnerPlayerId,
                isDraw,
                null,
                body.ended_At().toLocalDateTime()
        );

        publisher.publishEvent(internal);
    }
}
