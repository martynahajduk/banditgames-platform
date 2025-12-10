package kdg.be.team13.bandit_games.acl.chess;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import kdg.be.team13.bandit_games.acl.chess.messages.*;
import kdg.be.team13.bandit_games.acl.common.InternalEventPublisher;
import kdg.be.team13.bandit_games.common.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.util.List;

@Component
public class ChessExternalEventTranslator {

    private static final Logger log = LoggerFactory.getLogger(ChessExternalEventTranslator.class);

    private final InternalEventPublisher publisher;

    // more specialised mapper because of Java LocalDateTime deserialization issues
    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    public ChessExternalEventTranslator(final InternalEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void translate(String rawJson, String routingKey) {
        try {
            ChessExternalMessage message = switch (routingKey) {
                case "game.registered" ->
                        mapper.readValue(rawJson, ChessExternalGameRegisteredMessage.class);
                case "game.created" ->
                        mapper.readValue(rawJson, ChessExternalGameCreatedMessage.class);
                case "game.players.updated" ->
                        mapper.readValue(rawJson, ChessExternalGameUpdatedMessage.class);
                case "game.ended" ->
                        mapper.readValue(rawJson, ChessExternalGameEndedMessage.class);
                case "move.made" ->
                        mapper.readValue(rawJson, ChessExternalMoveMadeMessage.class);
                case "achievement.acquired" ->
                        mapper.readValue(rawJson, ChessExternalAchievementAcquiredMessage.class);
                default -> throw new IllegalArgumentException("Unknown routing key: " + routingKey);
            };

            routeToHandler(message, routingKey);

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse inbound RabbitMQ message", e);
        }
    }

    private void routeToHandler(ChessExternalMessage body, String routingKey) {
        switch (routingKey) {
            case "game.registered" ->
                    handleGameRegistered((ChessExternalGameRegisteredMessage) body);
            case "game.created" ->
                    handleGameCreated((ChessExternalGameCreatedMessage) body);
            case "game.players.updated" ->
                    handleGameUpdated((ChessExternalGameUpdatedMessage) body);
            case "game.ended" ->
                    handleGameEnded((ChessExternalGameEndedMessage) body);
            case "move.made" ->
                    handleMoveMade((ChessExternalMoveMadeMessage) body);
            case "achievement.acquired" ->
                    handleAchievementAcquired((ChessExternalAchievementAcquiredMessage) body);
            default ->
                    throw new IllegalArgumentException("Unhandled routing key: " + routingKey);
        }
    }

    private void handleGameRegistered(final ChessExternalGameRegisteredMessage body) {
        log.info("Received GameRegisteredEvent: {}", body);

        String fullUrl = body.frontendUrl(); // e.g. http://localhost:3333/game/...

        URI uri = URI.create(fullUrl);
        String hostAndPort = "http://" + uri.getHost() + ":" + uri.getPort();
        GameRegisteredEvent internal = new GameRegisteredEvent(
                body.registrationId(),
                "Chess",
                "A strategic 2-player game with white and black pieces.",
                hostAndPort,
                body.pictureUrl(),
                body.availableAchievements(),
                body.timestamp()
        );

        publisher.publishEvent(internal);
    }

    private void handleGameCreated(final ChessExternalGameCreatedMessage body) {
        log.info("Received GameCreatedEvent: {}", body);

        GameCreatedEvent internal = new GameCreatedEvent(
                body.gameId(),
                "HUMAN_VS_HUMAN",
                null,
                List.of(body.whitePlayerId(), body.blackPlayerId()),
                body.timestamp()
        );

        publisher.publishEvent(internal);
    }

    private void handleGameUpdated(final ChessExternalGameUpdatedMessage body) {
        log.info("Received GameUpdatedEvent: {}", body);

        GameUpdatedEvent internal = new GameUpdatedEvent(
                body.gameId(),
                List.of(body.whitePlayerId(), body.blackPlayerId()),
                body.timestamp()
        );

        publisher.publishEvent(internal);
    }

    private void handleGameEnded(final ChessExternalGameEndedMessage body) {
        log.info("Received GameEndedEvent: {}", body);

        boolean isDraw = "DRAW".equalsIgnoreCase(body.endReason()) || "DRAW".equalsIgnoreCase(body.winner());

        String winnerPlayerId = null;
        if (!isDraw && body.winner() != null) {
            if ("WHITE".equalsIgnoreCase(body.winner())) {
                winnerPlayerId = body.whitePlayerId();
            } else if ("BLACK".equalsIgnoreCase(body.winner())) {
                winnerPlayerId = body.blackPlayerId();
            }
        }

        GameEndedEvent internal = new GameEndedEvent(
                body.gameId(),
                winnerPlayerId,
                isDraw,
                body.totalMoves(),
                body.timestamp()
        );

        publisher.publishEvent(internal);
    }

    private void handleMoveMade(final ChessExternalMoveMadeMessage body) {
        log.info("Received MoveMadeEvent: {}", body);

        MoveMadeEvent internal = new MoveMadeEvent(
                body.gameId(),
                getPlayerIdFromMove(body.player(), body.whitePlayerId(), body.blackPlayerId()),
                body.moveNumber(),
                body.moveTime(),
                body.timestamp()
        );

        publisher.publishEvent(internal);
    }

    private String getPlayerIdFromMove(String player, String whitePlayerId, String blackPlayerId) {
        return "WHITE".equalsIgnoreCase(player) ? whitePlayerId : blackPlayerId;
    }

    private void handleAchievementAcquired(final ChessExternalAchievementAcquiredMessage body) {
        log.info("Received AchievementAcquiredEvent: {}", body);

        AchievementAcquiredEvent internal = new AchievementAcquiredEvent(
                body.gameId(),
                body.playerId(),
                body.achievementType(),
                body.achievementDescription(),
                body.timestamp()
        );

        publisher.publishEvent(internal);
    }
}
