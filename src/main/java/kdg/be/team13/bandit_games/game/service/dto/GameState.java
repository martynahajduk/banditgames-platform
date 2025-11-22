package kdg.be.team13.bandit_games.game.service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import kdg.be.team13.bandit_games.game.domain.GameSession;
import kdg.be.team13.bandit_games.game.domain.Move;
import kdg.be.team13.bandit_games.game.service.BoardConverter;

import java.util.List;

public record GameState(
        List<List<String>> board,

        @JsonProperty("current_player")  // Map snake_case from Python
        String currentPlayer,

        @JsonProperty("legal_moves")      // Map snake_case from Python
        List<MoveDTO> legalMoves,

        @JsonProperty("game_status")      // Map snake_case from Python
        String gameStatus,

        OutcomeDTO outcome
) {

    public static GameState from(final GameSession gameSession, final List<Move> legalMoves) {
        return new GameState(
                BoardConverter.to2d(gameSession.getBoard()),
                gameSession.getCurrentPlayer().getMark().name(),
                legalMoves.stream().map(move -> MoveDTO.from(move.getRow(), move.getCol())).toList(),
                gameSession.getStatus().name(),
                OutcomeDTO.from(gameSession.getOutcomes())
        );
    }




}