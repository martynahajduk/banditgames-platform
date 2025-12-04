package kdg.be.team13.bandit_games.acl.chess.adapter.in.messages;

import java.time.LocalDateTime;

public record ExternalGameCreatedMessage(
        String gameId,
        String whitePlayer,
        String blackPlayer,
        String currentFen,
        String status,
        String messageType,
        LocalDateTime timestamp
) {}
