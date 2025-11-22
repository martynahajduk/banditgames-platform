package kdg.be.team13.bandit_games.game.service;

import kdg.be.team13.bandit_games.game.domain.*;
import kdg.be.team13.bandit_games.game.exceptions.GameNotFoundException;
import kdg.be.team13.bandit_games.game.repository.TicTacToeRepository;
import kdg.be.team13.bandit_games.game.service.dto.GameState;
import kdg.be.team13.bandit_games.game.service.dto.MoveDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class GameService {

    private final TicTacToeRepository repository;
    private final GameEngine gameEngine; // port to Python game engine (not used yet here)

    public GameService(TicTacToeRepository repository, GameEngine gameEngine) {
        this.repository = repository;
        this.gameEngine = gameEngine;
    }


    public void startGame() {
        Board board = new Board();
        Game game = new Game(board, Player.X, GameStatus.IN_PROGRESS);
        repository.save(game);
    }

    /**
     * Returns the current game state (board + currentPlayer + legal moves)
     * for the given game id.
     */
    public GameState makeMove(UUID gameId, int row, int col) {
        Game game = repository.findById(gameId)
                .orElseThrow(() -> new GameNotFoundException("Game with id: " + gameId + " not found!"));

        Player currentPlayer = game.getCurrentPlayer();
        List<Move> legalMoves = getLegalMoves(game.getBoard(), currentPlayer);

        // 1. Build GameState DTO for Python
        GameState state = GameState.from(game, legalMoves);

        GameState updatedState = gameEngine
                .applyMove(state, MoveDTO.from(row, col));

        Board board = BoardConverter.from2d(updatedState.board());
        game.setBoard(board);

        // Update current player based on Python response
        game.setCurrentPlayer(Player.valueOf(updatedState.currentPlayer()));


        // Update game status
        GameStatus status = "FINISHED".equals(updatedState.gameStatus())
                ? GameStatus.FINISHED
                : GameStatus.IN_PROGRESS;
        game.setStatus(status);

        repository.save(game);

        return updatedState;
    }
    private List<Move> getLegalMoves(Board board, Player currentPlayer) {
        List<Move> legalMoves = new ArrayList<>();

        for (Cell cell : board.getBoard()) {
            if (cell.getValue() == Mark.EMPTY) {
                legalMoves.add(new Move(cell.getRow(), cell.getCol(), currentPlayer));
            }
        }
        return legalMoves;
    }


}
