package kdg.be.team13.bandit_games.game.service;

import kdg.be.team13.bandit_games.game.domain.enums.AiDifficulty;
import kdg.be.team13.bandit_games.game.service.dto.AIMoveDto;
import kdg.be.team13.bandit_games.game.service.dto.GameState;
import kdg.be.team13.bandit_games.game.service.dto.MoveDTO;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;



@Component
public class AgentEngineImpl implements AgentEngine {
    private final RestTemplate rest = new RestTemplate();
    private static final String AGENT_ENGINE_URL = "http://localhost:8000/api/move";

    @Override
    public MoveDTO move(GameState state, AiDifficulty aiDifficulty) {
        AiAgentRequest request = new AiAgentRequest(
                state.board(),
                state.currentPlayer(),
                state.legalMoves(),
                aiDifficulty.name()
        );

        // Changed from GameState.class to AiMoveResponse.class
        AiAgentResponse response = rest.postForObject(
                AGENT_ENGINE_URL,
                request,
                AiAgentResponse.class
        );

        // Extract and return only the chosen move
        if (response == null || response.getChosenMove() == null) {
            throw new IllegalStateException("AI did not return a valid move");
        }

        return response.getChosenMove();
    }

    // new method for AI-vs-AI with metadata
    @Override
    public AIMoveDto moveFull(GameState state, AiDifficulty difficulty) {

        AiAgentRequest request = new AiAgentRequest(
                state.board(),
                state.currentPlayer(),
                state.legalMoves(),
                difficulty.name()
        );

        AiAgentResponse response = rest.postForObject(
                AGENT_ENGINE_URL,
                request,
                AiAgentResponse.class
        );
        if (response == null || response.getChosenMove() == null) {
            throw new IllegalStateException("AI did not return a valid move (moveFull)");
        }
        String visitCountsJson     = response.getVisitCounts().toString();
        String actionScoresJson    = response.getActionScores().toString();
        String policyVectorJson    = response.getPolicyVector().toString();


        return new AIMoveDto(
                response.getChosenMove().row(),                // 1  row
                response.getChosenMove().col(),                // 2  col
                response.getMctsIterations(),                  // 3
                response.getExplorationConstant(),             // 4
                visitCountsJson,                               // 5
                actionScoresJson,                              // 6
                policyVectorJson,                              // 7
                response.getBestVisitCount(),                  // 8
                response.getBestQValue(),                      // 9
                response.getMoveConfidence(),                  // 10
                response.getBranchingFactor(),                 // 11
                response.getExploredActions(),                 // 12
                response.getMctsTreeSize(),                    // 13
                response.getRolloutCount(),                    // 14
                response.getRolloutDepthAverage(),             // 15
                response.getRolloutDepthMax(),                 // 16
                response.getMctsSearchDurationMs() != null
                        ? response.getMctsSearchDurationMs().longValue()
                        : null,                                // 17
                response.getAiLatencyMs() != null
                        ? response.getAiLatencyMs().longValue()
                        : null,                                // 18
                difficulty.name()                            // 19  aiDifficulty
        );
    }
}
