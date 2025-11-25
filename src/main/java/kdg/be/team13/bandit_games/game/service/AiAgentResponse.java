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

    public void setChosenMove(MoveDTO chosenMove) {
        this.chosenMove = chosenMove;
    }

    public Integer getMctsIterations() {
        return mctsIterations;
    }

    public void setMctsIterations(Integer mctsIterations) {
        this.mctsIterations = mctsIterations;
    }

    // Add other getters/setters if you need them for MCTS stats
}