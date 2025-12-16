package kdg.be.team13.bandit_games.acl.tictactoe.messages;

import java.time.OffsetDateTime;

public record TicTacToeExternalGameEndedMessage(String gameId, String winnerId, String winner,
                                                String result, OffsetDateTime ended_At)
        implements TicTacToeExternalMessage{
}
