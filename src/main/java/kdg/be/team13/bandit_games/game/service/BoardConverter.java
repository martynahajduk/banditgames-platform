package kdg.be.team13.bandit_games.game.service;

import kdg.be.team13.bandit_games.game.domain.Board;
import kdg.be.team13.bandit_games.game.domain.Cell;
import kdg.be.team13.bandit_games.game.domain.enums.Mark;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class BoardConverter {

    // Convert List<Cell> → Python 2D format
    public static List<List<String>> to2d(Board board) {
        // Initialize with empty strings instead of null
        String[][] grid = new String[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = ""; // Initialize all cells to empty string
            }
        }

        // Now populate with actual values
        for (Cell cell : board.getBoard()) {
            grid[cell.getRow()][cell.getCol()] =
                    cell.getValue() == Mark.EMPTY ? "" : cell.getValue().name();
        }

        return Arrays.stream(grid)
                .map(Arrays::asList)
                .toList();
    }

    // Convert Python 2D → your domain Board
    public static Board from2d(List<List<String>> pythonBoard) {
        List<Cell> cells = new ArrayList<>();

        for (int r = 0; r < pythonBoard.size(); r++) {
            for (int c = 0; c < pythonBoard.get(r).size(); c++) {
                String value = pythonBoard.get(r).get(c);
                Mark mark = switch (value) {
                    case "X" -> Mark.X;
                    case "O" -> Mark.O;
                    default -> Mark.EMPTY;
                };

                cells.add(new Cell(r, c, mark));
            }
        }

        return new Board(cells);
    }
}