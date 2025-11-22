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
        Player player1 = new Player();
        player1.setMark(Mark.X);
        Player player2 = new Player();
        player2.setMark(Mark.O);
        List<Player> players = new ArrayList<>();
        player1.setPlayerId(UUID.randomUUID());
        player2.setPlayerId(UUID.randomUUID());

        players.add(player1);
        players.add(player2);
        GameSession gameSession = new GameSession(GameStatus.IN_PROGRESS,board,players,player1);
        repository.save(gameSession);
    }

    /**
     * Returns the current game state (board + currentPlayer + legal moves)
     * for the given game id.
     */
    public GameState makeMove(UUID gameId, int row, int col) {
        GameSession gameSession = repository.findById(gameId)
                .orElseThrow(() -> new GameNotFoundException("Game with id: " + gameId + " not found!"));

        Player currentPlayer = gameSession.getCurrentPlayer();
        List<Move> legalMoves = getLegalMoves(gameSession.getBoard(), currentPlayer);

        // 1. Build GameState DTO for Python
        GameState state = GameState.from(gameSession, legalMoves);

        GameState updatedState = gameEngine
                .applyMove(state, MoveDTO.from(row, col));

        Board board = BoardConverter.from2d(updatedState.board());
        gameSession.setBoard(board);

        // Update current player based on Python response
        Mark nextTurn = Mark.valueOf(updatedState.currentPlayer());  // "X" or "O"

        Player nextPlayer = gameSession.getPlayers().stream()
                .filter(p -> p.getMark() == nextTurn)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Player with mark " + nextTurn + " not found"));

        gameSession.setCurrentPlayer(nextPlayer);


        // Update game status
        GameStatus status = "FINISHED".equals(updatedState.gameStatus())
                ? GameStatus.FINISHED
                : GameStatus.IN_PROGRESS;
        gameSession.setStatus(status);

        repository.save(gameSession);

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
