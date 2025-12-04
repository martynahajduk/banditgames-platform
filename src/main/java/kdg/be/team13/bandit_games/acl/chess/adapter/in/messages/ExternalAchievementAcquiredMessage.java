package kdg.be.team13.bandit_games.acl.chess.adapter.in.messages;

import java.time.LocalDateTime;

public record ExternalAchievementAcquiredMessage(
        String gameId,
        String playerId,
        String playerName,
        String achievementType,
        String achievementDescription,
        String messageType,
        LocalDateTime timestamp
) {}

