package kdg.be.team13.bandit_games.game.dto;

import kdg.be.team13.bandit_games.game.domain.*;
import java.util.List;
import java.util.UUID;

public record GameSessionDTO(UUID id, BoardDTO board, PlayerDTO currentPlayer, List<PlayerDTO> players,
                             String gameStatus, List<OutcomeDTO> outcomes, int moveNumber) {

    public static GameSessionDTO from(final GameSession gameSession){
        return new GameSessionDTO(gameSession.getId(), BoardDTO.from(gameSession.getBoard()),
                PlayerDTO.from(gameSession.getCurrentPlayer()), gameSession.getPlayers().stream().map(PlayerDTO::from).toList(),
                gameSession.getStatus().name(), gameSession.getOutcomes().stream().map(OutcomeDTO::from).toList(), gameSession.getMoveNumber()
        );
    }
}

