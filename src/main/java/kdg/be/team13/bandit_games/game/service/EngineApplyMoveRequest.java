package kdg.be.team13.bandit_games.game.service;

import kdg.be.team13.bandit_games.game.service.dto.MoveDTO;

import java.util.List;

public record EngineApplyMoveRequest(
        List<List<String>> board,    // Top-level field
        String currentPlayer,         // Top-level field
        MoveDTO move
) {

}
