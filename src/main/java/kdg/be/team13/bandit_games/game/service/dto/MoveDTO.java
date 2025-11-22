package kdg.be.team13.bandit_games.game.service.dto;


public record MoveDTO(
        int row,
        int col
) {

    public static MoveDTO from (int row, int col) {
        return new MoveDTO(row, col);
    }
}
