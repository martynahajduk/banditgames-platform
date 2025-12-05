package kdg.be.team13.bandit_games.acl.chess.messages;

import java.time.LocalDateTime;

public record ChessExternalAchievementAcquiredMessage(
        String gameId,
        String playerId,
        String playerName,
        String achievementType,
        String achievementDescription,
        String messageType,
        LocalDateTime timestamp
) implements ChessExternalMessage {}

