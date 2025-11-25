package kdg.be.team13.bandit_games.game.dto;

import kdg.be.team13.bandit_games.game.domain.Outcome;

public record OutcomeDTO(String gameResult, PlayerDTO playerOutcome) {
    public static OutcomeDTO from(final Outcome outcome) {
        return new OutcomeDTO(outcome.getResult().name(), PlayerDTO.from(outcome.getPlayer_outcome()));
    }
}
