package kdg.be.team13.bandit_games.gameLogging.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(schema="logging", name = "ai_gameplay_log")
public class AIGameplayLogEntry {

    @Id
    @Column(name = "log_id", nullable = false, updatable = false)
    private UUID logId;

    @Column(name = "game_session_id", nullable = false)
    private UUID gameSessionId;

    @Column(name = "player_id", nullable = false)
    private UUID playerId;

    @Column(name = "played_by", nullable = false)
    private String currentPlayer;

    @Column(name = "board_state", columnDefinition = "jsonb", nullable = false)
    @JdbcTypeCode(SqlTypes.JSON)
    private String boardStateJson;

    @Column(name = "legal_moves", columnDefinition = "jsonb", nullable = false)
    @JdbcTypeCode(SqlTypes.JSON)
    private String legalMovesJson;

    @Column(name = "chosen_move", columnDefinition = "jsonb", nullable = false)
    @JdbcTypeCode(SqlTypes.JSON)
    private String chosenMoveJson;

    @Column(name = "game_status", nullable = false)
    private String gameStatus;

    @Column(name = "logged_at", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "ai_difficulty")
    private String aiDifficulty;

    @Column(name = "outcome")
    private String outcome;

    // AI evaluations
    @Column(name = "mcts_iterations")
    private Integer mctsIterations;

    @Column(name = "exploration_constant")
    private Double explorationConstant;

    @Column(name = "visit_counts", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String visitCountsJson;

    @Column(name = "action_scores", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String actionScoresJson;

    @Column(name = "policy_vector", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String policyVectorJson;

    @Column(name = "best_visit_count")
    private Integer bestVisitCount;

    @Column(name = "best_q_value")
    private Double bestQValue;

    @Column(name = "move_confidence")
    private Double moveConfidence;

    @Column(name = "branching_factor")
    private Integer branchingFactor;

    @Column(name = "explored_actions")
    private Integer exploredActions;

    @Column(name = "mcts_tree_size")
    private Integer mctsTreeSize;

    @Column(name = "rollout_count")
    private Integer rolloutCount;

    @Column(name = "rollout_depth_average")
    private Double rolloutDepthAverage;

    @Column(name = "rollout_depth_max")
    private Integer rolloutDepthMax;

    @Column(name = "mcts_search_duration_ms")
    private Long mctsSearchDurationMs;

    @Column(name = "ai_latency_ms")
    private Long aiLatencyMs;

    protected AIGameplayLogEntry() {}

    public AIGameplayLogEntry(
            UUID gameSessionId,
            UUID playerId,
            String currentPlayer,
            String boardStateJson,
            String legalMovesJson,
            String chosenMoveJson,
            String gameStatus,
            LocalDateTime timestamp,
            Integer mctsIterations,
            Double explorationConstant,
            String visitCountsJson,
            String actionScoresJson,
            String policyVectorJson,
            Integer bestVisitCount,
            Double bestQValue,
            Double moveConfidence,
            Integer branchingFactor,
            Integer exploredActions,
            Integer mctsTreeSize,
            Integer rolloutCount,
            Double rolloutDepthAverage,
            Integer rolloutDepthMax,
            Long mctsSearchDurationMs,
            Long aiLatencyMs,
            String aiDifficulty,
            String outcome
    ) {
        this.logId = UUID.randomUUID();
        this.gameSessionId = gameSessionId;
        this.playerId = playerId;
        this.currentPlayer = currentPlayer;
        this.boardStateJson = boardStateJson;
        this.legalMovesJson = legalMovesJson;
        this.chosenMoveJson = chosenMoveJson;
        this.gameStatus = gameStatus;
        this.timestamp = timestamp;

        this.mctsIterations = mctsIterations;
        this.explorationConstant = explorationConstant;
        this.visitCountsJson = visitCountsJson;
        this.actionScoresJson = actionScoresJson;
        this.policyVectorJson = policyVectorJson;
        this.bestVisitCount = bestVisitCount;
        this.bestQValue = bestQValue;
        this.moveConfidence = moveConfidence;
        this.branchingFactor = branchingFactor;
        this.exploredActions = exploredActions;
        this.mctsTreeSize = mctsTreeSize;
        this.rolloutCount = rolloutCount;
        this.rolloutDepthAverage = rolloutDepthAverage;
        this.rolloutDepthMax = rolloutDepthMax;
        this.mctsSearchDurationMs = mctsSearchDurationMs;
        this.aiLatencyMs = aiLatencyMs;

        this.aiDifficulty = aiDifficulty;
        this.outcome = outcome;
    }

    public UUID getLogId() { return logId; }
    public UUID getGameSessionId() { return gameSessionId; }
    public UUID getPlayerId() { return playerId; }
    public String getCurrentPlayer() { return currentPlayer; }
    public String getBoardStateJson() { return boardStateJson; }
    public String getLegalMovesJson() { return legalMovesJson; }
    public String getChosenMoveJson() { return chosenMoveJson; }
    public String getGameStatus() { return gameStatus; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getAiDifficulty() { return aiDifficulty; }
    public String getOutcome() { return outcome; }

    public Integer getMctsIterations() { return mctsIterations; }
    public Double getExplorationConstant() { return explorationConstant; }
    public String getVisitCountsJson() { return visitCountsJson; }
    public String getActionScoresJson() { return actionScoresJson; }
    public String getPolicyVectorJson() { return policyVectorJson; }
    public Integer getBestVisitCount() { return bestVisitCount; }
    public Double getBestQValue() { return bestQValue; }

    public Double getMoveConfidence() { return moveConfidence; }
    public Integer getBranchingFactor() { return branchingFactor; }
    public Integer getExploredActions() { return exploredActions; }
    public Integer getMctsTreeSize() { return mctsTreeSize; }
    public Integer getRolloutCount() { return rolloutCount; }
    public Double getRolloutDepthAverage() { return rolloutDepthAverage; }
    public Integer getRolloutDepthMax() { return rolloutDepthMax; }
    public Long getMctsSearchDurationMs() { return mctsSearchDurationMs; }
    public Long getAiLatencyMs() { return aiLatencyMs; }
}
