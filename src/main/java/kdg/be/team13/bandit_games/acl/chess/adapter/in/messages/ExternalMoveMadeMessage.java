package kdg.be.team13.bandit_games.acl.chess.adapter.in.messages;

import java.time.LocalDateTime;

public record ExternalMoveMadeMessage(
        String gameId,
        String fromSquare,
        String toSquare,
        String sanNotation,
        String fenAfterMove,
        String player,
        Integer moveNumber,
        String whitePlayer,
        String blackPlayer,
        LocalDateTime moveTime,
        String messageType,
        LocalDateTime timestamp
) {}

