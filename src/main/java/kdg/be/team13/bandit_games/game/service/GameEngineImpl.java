package kdg.be.team13.bandit_games.game.service;

import kdg.be.team13.bandit_games.game.service.dto.GameState;
import kdg.be.team13.bandit_games.game.service.dto.MoveDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class GameEngineImpl implements GameEngine {
    private static final Logger log = LoggerFactory.getLogger(GameEngineImpl.class);
    private final RestTemplate rest = new RestTemplate();
    private static final String ENGINE_URL = "http://localhost:8000/api/game/move";

    @Override
    public GameState applyMove(GameState state, MoveDTO move) {
        log.error("Making a move {}", move);

        EngineApplyMoveRequest request = new EngineApplyMoveRequest(
                state.board(),
                state.currentPlayer(),
                move);


        return rest.postForObject(
                ENGINE_URL,
                request,
                GameState.class
        );
    }
}
