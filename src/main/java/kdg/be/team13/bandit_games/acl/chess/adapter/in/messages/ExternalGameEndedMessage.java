package kdg.be.team13.bandit_games.acl.chess.adapter.in.messages;

import java.time.LocalDateTime;

public record ExternalGameEndedMessage(
        String gameId,
        String whitePlayer,
        String blackPlayer,
        String finalFen,
        String endReason,
        String winner,
        Integer totalMoves,
        String messageType,
        LocalDateTime timestamp
) {}

