package kdg.be.team13.bandit_games.game.dto;

import kdg.be.team13.bandit_games.game.domain.Board;

import java.util.List;

public record BoardDTO(List<CellDTO> cells){
    public static BoardDTO from(final Board board){
        return new BoardDTO(board.getBoard().stream().map(CellDTO::from).toList());
    }
}
