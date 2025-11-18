package kdg.be.team13.bandit_games.gameplay.domain;

public class Cell {
    private Mark value;


    public Cell(Mark value) {
        this.value = value;
    }

    public Mark getValue() {
        return value;
    }
}
