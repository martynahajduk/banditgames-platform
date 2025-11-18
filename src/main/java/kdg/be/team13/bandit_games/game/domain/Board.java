package kdg.be.team13.bandit_games.game.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class Board {
    private Cell[][] board;

    public Board(Cell[][] board) {
        this.board = board;
    }

    public Board() {
    }

    public Cell[][] getBoard() {
        return board;
    }


}
