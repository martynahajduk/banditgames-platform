package kdg.be.team13.bandit_games.game.dto;

import kdg.be.team13.bandit_games.game.domain.Cell;

public record CellDTO(int row, int col, String mark) {
    public static CellDTO from(final Cell cell){
        return new CellDTO(cell.getRow(), cell.getCol(), cell.getValue().name());
    }
}
