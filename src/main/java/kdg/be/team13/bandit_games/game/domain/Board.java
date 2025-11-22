package kdg.be.team13.bandit_games.game.domain;


import jakarta.persistence.*;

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
    }

    public List<Cell> getBoard() {
        return board;
    }
}
