package kdg.be.team13.bandit_games.acl.chess.adapter.out;

import com.fasterxml.jackson.databind.ObjectMapper;
import kdg.be.team13.bandit_games.acl.chess.adapter.in.messages.ExternalAchievementAcquiredMessage;
import kdg.be.team13.bandit_games.acl.chess.adapter.in.messages.ExternalGameCreatedMessage;
import kdg.be.team13.bandit_games.acl.chess.adapter.in.messages.ExternalGameEndedMessage;
import kdg.be.team13.bandit_games.acl.chess.adapter.in.messages.ExternalGameRegisteredMessage;
import kdg.be.team13.bandit_games.acl.chess.adapter.in.messages.ExternalGameUpdatedMessage;
import kdg.be.team13.bandit_games.acl.chess.adapter.in.messages.ExternalMoveMadeMessage;
import kdg.be.team13.bandit_games.common.AchievementAcquiredEvent;
import kdg.be.team13.bandit_games.common.GameRegisteredEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ExternalEventTranslator {

    private static final Logger log = LoggerFactory.getLogger(ExternalEventTranslator.class);

    private final ObjectMapper mapper;

    private final ApplicationEventPublisher publisher;


    public ExternalEventTranslator(final ObjectMapper mapper, final ApplicationEventPublisher publisher) {
        this.mapper = mapper;
        this.publisher = publisher;
    }

    public void translate(String body, String routingKey) {

        switch (routingKey) {
            case "game.registered" -> handleGameRegistered(body);
            case "game.created" -> handleGameCreated(body);
            case "game.player.names.updated" -> handleGameUpdated(body);
            case "game.ended" -> handleGameEnded(body);
            case "move.made" -> handleMoveMade(body);
            case "achievement.acquired" -> handleAchievementAcquired(body);
            default -> {
                log.error("Unrecognized routing key: {}", routingKey);
                throw new IllegalArgumentException("Unrecognized routing key: " + routingKey);
            }
        }
    }

    private void handleGameRegistered(final String body) {
        try {
             ExternalGameRegisteredMessage external =
                    mapper.readValue(body, ExternalGameRegisteredMessage.class);

            System.out.println("Received GameRegisteredEvent: " + external);

            GameRegisteredEvent internal = new GameRegisteredEvent(
                    external.registrationId(),
                    "Chess",
                    "A strategic 2-player game with white and black pieces.",
                    external.frontendUrl(),
                    external.pictureUrl(),
                    external.availableAchievements(),
                    external.messageType(),
                    external.timestamp()
            );

            publisher.publishEvent(internal);

        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize GameRegisteredEvent", e);
        }
    }

    private void handleGameCreated(final String body) {
        try {
            ExternalGameCreatedMessage external =
                    mapper.readValue(body, ExternalGameCreatedMessage.class);

            System.out.println("Received GameCreatedEvent: " + external);

            //:TODO Map ExternalGameCreatedMessage to internal GameCreatedEvent and publish


        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize GameCreatedEvent", e);
        }
    }

    private void handleGameUpdated(final String body) {
        try {
            ExternalGameUpdatedMessage external =
                    mapper.readValue(body, ExternalGameUpdatedMessage.class);

            System.out.println("Received GameUpdatedEvent: " + external);

            //:TODO Map ExternalGameUpdatedMessage to internal GameUpdatedEvent and publish

        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize GameUpdatedEvent", e);
        }
    }

    private void handleGameEnded(final String body) {
        try {
            ExternalGameEndedMessage external =
                    mapper.readValue(body, ExternalGameEndedMessage.class);

            System.out.println("Received GameEndedEvent: " + external);

            //:TODO Map ExternalGameEndedMessage to internal GameEndedEvent (winner/loser/outcome) and publish

        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize GameEndedEvent", e);
        }
    }

    private void handleMoveMade(final String body) {
        try {
            ExternalMoveMadeMessage external =
                    mapper.readValue(body, ExternalMoveMadeMessage.class);

            System.out.println("Received MoveMadeEvent: " + external);

            //:TODO Map ExternalMoveMadeMessage to internal MoveMadeEvent and publish

        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize MoveMadeEvent", e);
        }
    }

    private void handleAchievementAcquired(final String body) {
        try {
            ExternalAchievementAcquiredMessage external =
                    mapper.readValue(body, ExternalAchievementAcquiredMessage.class);

            System.out.println("Received AchievementAcquiredEvent: " + external);

            AchievementAcquiredEvent internal = new AchievementAcquiredEvent(
                    external.gameId(),
                    external.playerId(),
                    external.playerName(),
                    external.achievementType(),
                    external.achievementDescription(),
                    external.timestamp()
            );

            publisher.publishEvent(internal);

        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize AchievementAcquiredEvent", e);
        }
    }
}
