package kdg.be.team13.bandit_games.game.service.dto;

import kdg.be.team13.bandit_games.game.domain.Cell;
import kdg.be.team13.bandit_games.game.domain.Game;
import kdg.be.team13.bandit_games.game.domain.Move;

import java.util.Arrays;
import java.util.List;

public record GameState(
        List<List<String>> board,
        String currentPlayer,
        List<MoveDTO> legalMoves,
        String gameStatus
) {

    public static GameState from( final Game game, final List<Move> legalMoves ){
        return new GameState(
                convertBoard(game.getBoard().getBoard()),
                game.getCurrentPlayer().name(),
                legalMoves.stream().map(move -> MoveDTO.from(move.getRow(), move.getCol())).toList(),
                game.getStatus().name()
        );
    }
    private static List<List<String>> convertBoard(Cell[][] grid) {
        return Arrays.stream(grid)
                .map(row ->
                        Arrays.stream(row)
                                .map(cell -> switch (cell.getValue()) {
                                    case X -> "X";
                                    case O -> "O";
                                    case EMPTY -> "";
                                })
                                .toList()
                )
                .toList();
    }


}
