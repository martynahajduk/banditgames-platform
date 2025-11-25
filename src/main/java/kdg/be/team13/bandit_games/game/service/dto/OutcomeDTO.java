package kdg.be.team13.bandit_games.game.service.dto;

import kdg.be.team13.bandit_games.game.domain.enums.GameResult;
import kdg.be.team13.bandit_games.game.domain.Outcome;

import java.util.List;

public record OutcomeDTO(
        String result,
        String winner // "X", "O", or null
) {

    public static OutcomeDTO from(List<Outcome> outcomes) {
        if (outcomes == null || outcomes.isEmpty()) {
            return new OutcomeDTO("NONE", null);
        }

        // Find the winner (the outcome with WIN result)
        Outcome winnerOutcome = outcomes.stream()
                .filter(o -> o.getResult() == GameResult.WIN)
                .findFirst()
                .orElse(null);

        if (winnerOutcome != null) {
            return new OutcomeDTO(
                    "WIN",
                    winnerOutcome.getPlayer_outcome().getMark().name()
            );
        }

        // If no winner, it's a draw
        return new OutcomeDTO("DRAW", null);
    }

}
