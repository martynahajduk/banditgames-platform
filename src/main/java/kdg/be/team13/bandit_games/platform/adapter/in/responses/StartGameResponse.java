package kdg.be.team13.bandit_games.platform.adapter.in.responses;

import java.util.List;
import java.util.UUID;

public record StartGameResponse(UUID lobbyId,
                                UUID hostId,
                                UUID gameId,
                                List<UUID> players,
                                List<UUID> invitedPlayers,
                                String status,
                                String gameUrl) {
}
