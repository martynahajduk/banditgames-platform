package kdg.be.team13.bandit_games.gameplay.domain;

public class Board {
    private Cell[][] board;

    public Board(Cell[][] board) {
        this.board = board;
    }
    public Cell[][] getBoard() {
        return board;
    }
}
