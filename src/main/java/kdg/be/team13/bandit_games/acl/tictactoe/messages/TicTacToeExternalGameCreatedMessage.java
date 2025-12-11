package kdg.be.team13.bandit_games.acl.tictactoe.messages;

import java.time.OffsetDateTime;
import java.util.List;

public record TicTacToeExternalGameCreatedMessage(
        String gameSessionId,
        List<String> players,
        String matchType,
        String aiDifficulty,
        String messageType,
        OffsetDateTime timestamp
) implements TicTacToeExternalMessage{
}
