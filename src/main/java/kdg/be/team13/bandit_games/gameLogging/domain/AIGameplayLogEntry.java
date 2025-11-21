package kdg.be.team13.bandit_games.gameLogging.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "ai_gameplay_log")
public class AIGameplayLogEntry {

    @Id
    @Column(name = "log_id", nullable = false, updatable = false)
    private UUID logId;

    @Column(name = "game_id", nullable = false)
    private UUID gameId;

    @Column(name = "game_session_id", nullable = false)
    private UUID gameSessionId;

    @Column(name = "player_id", nullable = false)
    private UUID playerId;

    @Column(name = "played_by", nullable = false)
    private String currentPlayer;

    @Column(name = "board_state", columnDefinition = "jsonb", nullable = false)
    private String boardStateJson;

    @Column(name = "legal_moves", columnDefinition = "jsonb", nullable = false)
    private String legalMovesJson;

    @Column(name = "chosen_move", columnDefinition = "jsonb", nullable = false)
    private String chosenMoveJson;

    @Column(name = "game_status", nullable = false)
    private String gameStatus;

    @Column(name = "logged_at", nullable = false)
    private LocalDateTime timestamp;

    // AI evaluations
    @Column(name = "mcts_iterations")
    private Integer mctsIterations;

    @Column(name = "mcts_simulation_depth")
    private Integer mctsSimulationDepth;

    @Column(name = "time_budget_ms")
    private Integer timeBudgetMs;

    @Column(name = "exploration_constant")
    private Double explorationConstant;

    @Column(name = "visit_counts", columnDefinition = "jsonb")
    private String visitCountsJson;

    @Column(name = "action_scores", columnDefinition = "jsonb")
    private String actionScoresJson;

    @Column(name = "policy_vector", columnDefinition = "jsonb")
    private String policyVectorJson;

    @Column(name = "best_visit_count")
    private Integer bestVisitCount;

    @Column(name = "best_q_value")
    private Double bestQValue;

    @Column(name = "is_terminal")
    private Boolean isTerminal;

    @Column(name = "outcome")
    private String outcome;

    @Column(name = "reward")
    private Double reward;

    @Column(name = "heuristic_value")
    private Double heuristicValue;

    @Column(name = "ai_latency_ms")
    private Long aiLatencyMs;

    @Column(name = "ai_difficulty")
    private String aiDifficulty;

    protected AIGameplayLogEntry() {}

    // FULL constructor with all fields
    public AIGameplayLogEntry(
            UUID gameId,
            UUID gameSessionId,
            UUID playerId,
            String currentPlayer,
            String boardStateJson,
            String legalMovesJson,
            String chosenMoveJson,
            String gameStatus,
            LocalDateTime timestamp,
            Integer mctsIterations,
            Integer mctsSimulationDepth,
            Integer timeBudgetMs,
            Double explorationConstant,
            String visitCountsJson,
            String actionScoresJson,
            String policyVectorJson,
            Integer bestVisitCount,
            Double bestQValue,
            Boolean isTerminal,
            String outcome,
            Double reward,
            Double heuristicValue,
            Long aiLatencyMs,
            String aiDifficulty
    ) {
        this.logId = UUID.randomUUID();
        this.gameId = gameId;
        this.gameSessionId = gameSessionId;
        this.playerId = playerId;
        this.currentPlayer = currentPlayer;
        this.boardStateJson = boardStateJson;
        this.legalMovesJson = legalMovesJson;
        this.chosenMoveJson = chosenMoveJson;
        this.gameStatus = gameStatus;
        this.timestamp = timestamp;
        this.mctsIterations = mctsIterations;
        this.mctsSimulationDepth = mctsSimulationDepth;
        this.timeBudgetMs = timeBudgetMs;
        this.explorationConstant = explorationConstant;
        this.visitCountsJson = visitCountsJson;
        this.actionScoresJson = actionScoresJson;
        this.policyVectorJson = policyVectorJson;
        this.bestVisitCount = bestVisitCount;
        this.bestQValue = bestQValue;
        this.isTerminal = isTerminal;
        this.outcome = outcome;
        this.reward = reward;
        this.heuristicValue = heuristicValue;
        this.aiLatencyMs = aiLatencyMs;
        this.aiDifficulty = aiDifficulty;
    }

    // GETTERS — all fields exposed, no setters (immutable log)
    public UUID getLogId() { return logId; }
    public UUID getGameId() { return gameId; }
    public UUID getGameSessionId() { return gameSessionId; }
    public UUID getPlayerId() { return playerId; }
    public String getCurrentPlayer() { return currentPlayer; }
    public String getBoardStateJson() { return boardStateJson; }
    public String getLegalMovesJson() { return legalMovesJson; }
    public String getChosenMoveJson() { return chosenMoveJson; }
    public String getGameStatus() { return gameStatus; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Integer getMctsIterations() { return mctsIterations; }
    public Integer getMctsSimulationDepth() { return mctsSimulationDepth; }
    public Integer getTimeBudgetMs() { return timeBudgetMs; }
    public Double getExplorationConstant() { return explorationConstant; }
    public String getVisitCountsJson() { return visitCountsJson; }
    public String getActionScoresJson() { return actionScoresJson; }
    public String getPolicyVectorJson() { return policyVectorJson; }
    public Integer getBestVisitCount() { return bestVisitCount; }
    public Double getBestQValue() { return bestQValue; }
    public Boolean getIsTerminal() { return isTerminal; }
    public String getOutcome() { return outcome; }
    public Double getReward() { return reward; }
    public Double getHeuristicValue() { return heuristicValue; }
    public Long getAiLatencyMs() { return aiLatencyMs; }
    public String getAiDifficulty() { return aiDifficulty; }
}
