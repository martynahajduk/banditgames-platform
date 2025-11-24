package kdg.be.team13.bandit_games.game.service;

import kdg.be.team13.bandit_games.common.GameStartedEvent;
import jakarta.transaction.Transactional;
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
@Transactional
public class GameService {

    private final TicTacToeRepository repository;
    private final GameEngine gameEngine; // port to Python game engine (not used yet here)

    public GameService(TicTacToeRepository repository, GameEngine gameEngine) {
        this.repository = repository;
        this.gameEngine = gameEngine;
    }


    public void startGame(GameStartedEvent event) {
        Board board = new Board();

        List<Player> players = buildPlayers(event.players(), GameMode.valueOf(event.matchType()));

        Player current = players.stream()
                .filter(p -> p.getMark() == Mark.X)
                .findFirst()
                .orElseThrow();

        GameSession session = new GameSession(
                GameStatus.IN_PROGRESS,
                board,
                players,
                current
        );
        repository.save(session);
    }

    /**
     * Returns the current game state (board + currentPlayer + legal moves)
     * for the given game id.
     */
    public GameState makeMove(UUID gameId, int row, int col) {

        GameSession gameSession = repository.findById(gameId)
                .orElseThrow(() -> new GameNotFoundException("Game " + gameId + " not found"));

        // Check if game is already finished
        if (gameSession.getStatus() == GameStatus.FINISHED) {
            throw new IllegalStateException("Game is already finished");
        }

        // 1. Build game state for Python
        List<Move> legalMoves = getLegalMoves(gameSession.getBoard(), gameSession.getCurrentPlayer());
        GameState state = GameState.from(gameSession, legalMoves);

        // 2. Call Python engine
        GameState updatedState = gameEngine.applyMove(state, MoveDTO.from(row, col));

        // 3. Apply changes (clean helper method)
        applyUpdatedState(gameSession, updatedState);

        repository.save(gameSession);

        return updatedState;
    }


    /// helper methods so the makemove method isn't as long as my prog6 frontend code
    private void applyUpdatedState(GameSession session, GameState updated) {
        updateBoard(session, updated);
        updateCurrentPlayer(session, updated);
        updateStatus(session, updated);
        updateOutcome(session, updated);
    }

    private void updateBoard(GameSession session, GameState updated) {
        Board board = BoardConverter.from2d(updated.board());
        session.setBoard(board);
    }

    private void updateCurrentPlayer(GameSession session, GameState updated) {
        Mark next = Mark.valueOf(updated.currentPlayer());

        Player nextPlayer = session.getPlayers().stream()
                .filter(p -> p.getMark() == next)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Player with mark " + next + " not found"));

        session.setCurrentPlayer(nextPlayer);
    }

    private void updateStatus(GameSession session, GameState updated) {
        if ("FINISHED".equals(updated.gameStatus())) {
            session.setStatus(GameStatus.FINISHED);
        } else {
            session.setStatus(GameStatus.IN_PROGRESS);
        }
    }

    private void updateOutcome(GameSession session, GameState updated) {
        if (updated.outcome() == null || "NONE".equals(updated.outcome().result())) {
            session.setOutcomes(new ArrayList<>());
            return;
        }

        String result = updated.outcome().result();
        String winnerMark = updated.outcome().winner();

        List<Outcome> outcomes = new ArrayList<>();

        if ("WIN".equals(result)) {
            // Create outcome for winner
            Player winner = session.getPlayers().stream()
                    .filter(p -> p.getMark().name().equals(winnerMark))
                    .findFirst().orElseThrow();
            outcomes.add(new Outcome(GameResult.WIN,winner));

            // Create outcome for loser
            Player loser = session.getPlayers().stream()
                    .filter(p -> !p.getMark().name().equals(winnerMark))
                    .findFirst().orElseThrow();
            outcomes.add(new Outcome(GameResult.LOSS,loser));

        } else if ("DRAW".equals(result)) {
            // Both players get DRAW
            for (Player player : session.getPlayers()) {
                outcomes.add(new Outcome(GameResult.DRAW,player));
            }
        }

        session.setOutcomes(outcomes);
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
    private List<Player> buildPlayers(List<UUID> ids, GameMode mode) {
        List<Player> players = new ArrayList<>();

        switch (mode) {

            case HUMAN_VS_HUMAN -> {
                players.add(new Player(ids.get(0), Mark.X));
                players.add(new Player(ids.get(1), Mark.O));
            }

            case HUMAN_VS_AI -> {
                players.add(new Player(ids.get(0), Mark.X));
                players.add(Player.ai(Mark.O));
            }

            case AI_VS_AI -> {
                players.add(Player.ai(Mark.X));
                players.add(Player.ai(Mark.O));
            }
        }
        return players;
    }

    public GameSession getGameSession(final UUID gameSessionId){
        return repository.findById(gameSessionId).orElseThrow(
                () -> new GameNotFoundException("Game session" + gameSessionId + " not found!"));
    }

}