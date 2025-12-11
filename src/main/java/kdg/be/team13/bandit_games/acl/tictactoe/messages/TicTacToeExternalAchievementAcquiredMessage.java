package kdg.be.team13.bandit_games.acl.tictactoe.messages;

import java.time.OffsetDateTime;

public record TicTacToeExternalAchievementAcquiredMessage(String gameSessionId,
                                                          String playerId,
                                                          String name,
                                                          String description,
                                                          OffsetDateTime timestamp) implements TicTacToeExternalMessage{
}
