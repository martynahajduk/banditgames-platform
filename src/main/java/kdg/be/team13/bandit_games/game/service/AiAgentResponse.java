package kdg.be.team13.bandit_games.game.service;

import com.fasterxml.jackson.annotation.JsonProperty;
import kdg.be.team13.bandit_games.game.service.dto.MoveDTO;

import java.util.Map;

public class AiAgentResponse {
    @JsonProperty("chosenMove")
    private MoveDTO chosenMove;

    @JsonProperty("mctsIterations")
    private Integer mctsIterations;

    @JsonProperty("explorationConstant")
    private Double explorationConstant;

    @JsonProperty("visitCounts")
    private Map<String, Integer> visitCounts;

    @JsonProperty("actionScores")
    private Map<String, Double> actionScores;

    @JsonProperty("policyVector")
    private Map<String, Double> policyVector;

    @JsonProperty("bestVisitCount")
    private Integer bestVisitCount;

    @JsonProperty("bestQValue")
    private Double bestQValue;

    @JsonProperty("moveConfidence")
    private Double moveConfidence;

    @JsonProperty("branchingFactor")
    private Integer branchingFactor;

    @JsonProperty("rolloutCount")
    private Integer rolloutCount;

    @JsonProperty("rolloutDepthAverage")
    private Double rolloutDepthAverage;

    @JsonProperty("rolloutDepthMax")
    private Integer rolloutDepthMax;

    @JsonProperty("exploredActions")
    private Integer exploredActions;

    @JsonProperty("mctsTreeSize")
    private Integer mctsTreeSize;

    @JsonProperty("aiLatencyMs")
    private Integer aiLatencyMs;

    @JsonProperty("mctsSearchDurationMs")
    private Integer mctsSearchDurationMs;

    // Getters and setters
    public MoveDTO getChosenMove() {
        return chosenMove;
    }

    public Integer getMctsIterations() {
        return mctsIterations;
    }

    public Double getExplorationConstant() {
        return explorationConstant;
    }

    public Map<String, Integer> getVisitCounts() {
        return visitCounts;
    }

    public Map<String, Double> getActionScores() {
        return actionScores;
    }

    public Map<String, Double> getPolicyVector() {
        return policyVector;
    }

    public Integer getBestVisitCount() {
        return bestVisitCount;
    }

    public Double getBestQValue() {
        return bestQValue;
    }

    public Double getMoveConfidence() {
        return moveConfidence;
    }

    public Integer getBranchingFactor() {
        return branchingFactor;
    }

    public Integer getRolloutCount() {
        return rolloutCount;
    }

    public Double getRolloutDepthAverage() {
        return rolloutDepthAverage;
    }

    public Integer getRolloutDepthMax() {
        return rolloutDepthMax;
    }

    public Integer getExploredActions() {
        return exploredActions;
    }

    public Integer getMctsTreeSize() {
        return mctsTreeSize;
    }

    public Integer getAiLatencyMs() {
        return aiLatencyMs;
    }

    public Integer getMctsSearchDurationMs() {
        return mctsSearchDurationMs;
    }
}