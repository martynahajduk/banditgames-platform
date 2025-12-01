package kdg.be.team13.bandit_games.game.domain;


import jakarta.persistence.*;
import kdg.be.team13.bandit_games.game.domain.enums.Mark;

import java.util.ArrayList;
import java.util.List;


@Embeddable

public class Board {

    @ElementCollection
    @CollectionTable(name = "board_cells",schema = "kdg_tic_tac_toe", joinColumns = @JoinColumn(name = "game_id"))
    private List<Cell> board;

    public Board(List<Cell> board) {
        this.board = board;
    }

    public Board() {
        this.board = new ArrayList<>();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                this.board.add(new Cell(r, c, Mark.EMPTY));
            }
        }
    }


    public List<Cell> getBoard() {
        return board;
    }
}
