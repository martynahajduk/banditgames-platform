package kdg.be.team13.bandit_games.game.service;

import kdg.be.team13.bandit_games.game.domain.enums.AiDifficulty;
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
}
