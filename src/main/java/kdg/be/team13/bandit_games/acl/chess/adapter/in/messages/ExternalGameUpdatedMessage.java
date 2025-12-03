package kdg.be.team13.bandit_games.acl.chess.adapter.in.messages;

import java.time.LocalDateTime;

public record ExternalGameUpdatedMessage(
        String gameId,
        String whitePlayer,
        String blackPlayer,
        String currentFen,
        String status,
        String updateType,
        String messageType,
        LocalDateTime timestamp
) {}

