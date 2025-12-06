package kdg.be.team13.bandit_games.acl.chess.messages;

import java.time.LocalDateTime;

public record ChessExternalGameEndedMessage(
        String gameId,
        String whitePlayerId,
        String whitePlayerName,
        String blackPlayerId,
        String blackPlayerName,
        String finalFen,
        String endReason,
        String winner,
        Integer totalMoves,
        String messageType,
        LocalDateTime timestamp
) implements ChessExternalMessage {}

