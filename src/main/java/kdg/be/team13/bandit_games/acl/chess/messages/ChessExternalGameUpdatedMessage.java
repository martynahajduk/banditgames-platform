package kdg.be.team13.bandit_games.acl.chess.messages;

import java.time.LocalDateTime;

public record ChessExternalGameUpdatedMessage(
        String gameId,
        String whitePlayer,
        String blackPlayer,
        String currentFen,
        String status,
        String updateType,
        String messageType,
        LocalDateTime timestamp
) implements ChessExternalMessage {}

