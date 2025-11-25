package kdg.be.team13.bandit_games.platform.port.in.commands;

import kdg.be.team13.bandit_games.platform.domain.AiDifficulty;
import kdg.be.team13.bandit_games.platform.domain.MatchType;

import java.util.UUID;

public record StartGameCommand(
       UUID lobbyId,
       MatchType matchType,
       AiDifficulty difficulty

) {
}
