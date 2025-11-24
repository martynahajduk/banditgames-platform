package kdg.be.team13.bandit_games.platform.adapter.in.responses;

import kdg.be.team13.bandit_games.platform.domain.PlayerId;

import java.util.List;
import java.util.UUID;

public record LobbyResponse(
        UUID lobbyId,
        UUID hostId,
        UUID gameId,
        List<UUID> players,
        List<UUID> invitedPlayers,
        String status
) {

}
