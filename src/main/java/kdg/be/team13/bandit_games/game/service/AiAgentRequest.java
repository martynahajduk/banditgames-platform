package kdg.be.team13.bandit_games.game.service;


import kdg.be.team13.bandit_games.game.service.dto.MoveDTO;

import java.util.List;

public record AiAgentRequest(
        List<List<String>> board,
        String currentPlayer,
        List<MoveDTO> legalMoves,
        String aiDifficulty
        ) {
}
