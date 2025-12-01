package kdg.be.team13.bandit_games.game.service;

import kdg.be.team13.bandit_games.game.domain.enums.AiDifficulty;
import kdg.be.team13.bandit_games.game.service.dto.GameState;
import kdg.be.team13.bandit_games.game.service.dto.MoveDTO;

public interface AgentEngine {


    MoveDTO move(GameState state, AiDifficulty aiDifficulty);
}
