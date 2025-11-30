package kdg.be.team13.bandit_games.game.service;

import com.fasterxml.jackson.core.JsonProcessingException;

import com.fasterxml.jackson.databind.ObjectMapper;
import kdg.be.team13.bandit_games.common.GameStartedEvent;
import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.common.MoveMadeEvent;
import kdg.be.team13.bandit_games.game.controller.AiMoveEventPublisher;
import kdg.be.team13.bandit_games.game.domain.*;
import kdg.be.team13.bandit_games.game.domain.enums.*;
import kdg.be.team13.bandit_games.game.exceptions.GameNotFoundException;
import kdg.be.team13.bandit_games.game.repository.TicTacToeRepository;
import kdg.be.team13.bandit_games.game.service.dto.AIMoveDto;
import kdg.be.team13.bandit_games.game.service.dto.GameState;
import kdg.be.team13.bandit_games.game.service.dto.MoveDTO;
import kdg.be.team13.bandit_games.game.service.dto.SimulationResult;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class GameService {

    private final TicTacToeRepository repository;
    private final GameEngine gameEngine; // port to Python game engine
    private final AgentEngine agentEngine;
    private final AiMoveEventPublisher aiMoveEventPublisher;
    private final ObjectMapper objectMapper;


    public GameService(TicTacToeRepository repository, GameEngine gameEngine, AgentEngine agentEngine, AiMoveEventPublisher aiMoveEventPublisher, ObjectMapper objectMapper) {
        this.repository = repository;
        this.gameEngine = gameEngine;
        this.agentEngine = agentEngine;
        this.aiMoveEventPublisher = aiMoveEventPublisher;
        this.objectMapper = objectMapper;
    }

    public void startGame(GameStartedEvent event) {
        Board board = new Board();

        List<Player> players = buildPlayers(event.players(),
                GameMode.valueOf(event.matchType()),
                AiDifficulty.valueOf(event.aiDifficulty())
        );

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

        // 2. Call Python engine to apply the human move
        GameState updatedState = gameEngine.applyMove(state, MoveDTO.from(row, col));

        // 3. Apply changes to session
        applyUpdatedState(gameSession, updatedState);

        // 4. If next player is AI, let them make their move
        applyAIMoveIfNeeded(gameSession);


        repository.save(gameSession);

        // Return the final state after both human and AI moves (if applicable)
        legalMoves = getLegalMoves(gameSession.getBoard(), gameSession.getCurrentPlayer());
        return GameState.from(gameSession, legalMoves);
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

    private List<Player> buildPlayers(List<UUID> ids, GameMode mode, AiDifficulty difficulty) {
        return switch (mode) {

            case HUMAN_VS_HUMAN -> {
                yield List.of(
                        Player.human(ids.get(0), Mark.X),
                        Player.human(ids.get(1), Mark.O)
                );
            }

            case HUMAN_VS_AI -> {
                yield List.of(
                        Player.human(ids.get(0), Mark.X),
                        Player.ai(Mark.O, difficulty != null ? difficulty : AiDifficulty.MEDIUM)
                );
            }

            case AI_VS_AI -> {
                yield List.of(
                        Player.ai(Mark.X, difficulty != null ? difficulty : AiDifficulty.MEDIUM),
                        Player.ai(Mark.O, difficulty != null ? difficulty : AiDifficulty.MEDIUM)
                );
            }
        };
    }

    private void applyAIMoveIfNeeded(GameSession session) {
        Player current = session.getCurrentPlayer();

        if (!current.getType().equals(PlayerType.AI)) {
            return; // nothing to do
        }

        // Build state to send to AI
        List<Move> legalMoves = getLegalMoves(session.getBoard(), current);
        GameState state = GameState.from(session, legalMoves);

        // Get ONLY the AI's chosen move from Python (not the full state)
        MoveDTO aiMove = agentEngine.move(state, current.getAiDifficulty());

        // Apply the AI's move using the game engine (which returns updated state)
        GameState updatedState = gameEngine.applyMove(state, aiMove);

        // Apply the updated state to the session
        applyUpdatedState(session, updatedState);
    }
    public GameSession getGameSession(final UUID gameSessionId){
        return repository.findById(gameSessionId).orElseThrow(
                () -> new GameNotFoundException("Game session" + gameSessionId + " not found!"));
    }

    public SimulationResult simulateAIVsAI(int iterations, String difficulty) throws JsonProcessingException {

        int aiXWins = 0;
        int aiOWins = 0;
        int draws = 0;

        AiDifficulty aiDifficulty = AiDifficulty.valueOf(difficulty);

        for (int i = 0; i < iterations; i++) {

            // --- 1. Create synthetic game session (NOT saved to DB)
            UUID simulationSessionId = UUID.randomUUID();

            Board board = new Board();
            BoardConverter.to2d(board);


            Player aiX = Player.ai(Mark.X, aiDifficulty);
            Player aiO = Player.ai(Mark.O, aiDifficulty);

            List<Player> players = List.of(aiX, aiO);
            Player current = aiX;

            GameSession session = new GameSession(
                    GameStatus.IN_PROGRESS,
                    board,
                    players,
                    current
            );

            // --- 2. Play until FINISHED
            while (session.getStatus() != GameStatus.FINISHED) {

                // Build state for agent
                List<Move> legalMoves = getLegalMoves(session.getBoard(), session.getCurrentPlayer());
                GameState state = GameState.from(session, legalMoves);

                // AI selects move + metadata
                AIMoveDto aiMove = agentEngine.moveFull(state, current.getAiDifficulty());

                // Apply move through Python game engine
                GameState updatedState = gameEngine.applyMove(
                        state,
                        aiMove.toMoveDTO() // convert down to MoveDTO
                );

                // Update the local Java session
                applyUpdatedState(session, updatedState);
                updateStatus(session, updatedState);
                updateOutcome(session, updatedState);

                // --- 3. Publish the AI move event for logging ONLY IN AI VS AI
                aiMoveEventPublisher.publish(new MoveMadeEvent(
                        simulationSessionId,
                        current.getPlayerId(),
                        current.getMark().name(),
                        objectMapper.writeValueAsString(board),
                         objectMapper.writeValueAsString(legalMoves),
                        objectMapper.writeValueAsString(aiMove),
                        updatedState.gameStatus(),
                        LocalDateTime.now(),

                        aiMove.mctsIterations(),
                        aiMove.explorationConstant(),
                        objectMapper.writeValueAsString(aiMove.visitCountsJson()),
                        objectMapper.writeValueAsString(aiMove.actionScoresJson()),
                        objectMapper.writeValueAsString(aiMove.policyVectorJson()),
                        aiMove.bestVisitCount(),
                        aiMove.bestQValue(),
                        aiMove.moveConfidence(),
                        aiMove.branchingFactor(),
                        aiMove.exploredActions(),
                        aiMove.mctsTreeSize(),
                        aiMove.rolloutCount(),
                        aiMove.rolloutDepthAverage(),
                        aiMove.rolloutDepthMax(),
                        aiMove.mctsSearchDurationMs(),
                        aiMove.aiLatencyMs(),
                        aiMove.aiDifficulty(),

                        updatedState.outcome() != null ? updatedState.outcome().result() : null
                ));

                // Switch AI turn
                current = session.getCurrentPlayer();
            }

            // --- 4. Determine winner
            if (!session.getOutcomes().isEmpty()) {
                Outcome result = session.getOutcomes().get(0);

                if (result.getResult() == GameResult.WIN) {
                    if (result.getPlayer_outcome().getMark() == Mark.X) aiXWins++;
                    else aiOWins++;
                } else {
                    draws++;
                }
            } else {
                draws++;
            }
        }

        // --- 5. Return aggregated results
        return new SimulationResult(aiXWins, aiOWins, draws);
    }



}