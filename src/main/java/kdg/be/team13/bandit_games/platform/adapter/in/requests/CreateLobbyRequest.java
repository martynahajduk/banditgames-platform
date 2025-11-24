package kdg.be.team13.bandit_games.platform.adapter.in.requests;

import java.util.UUID;

public record CreateLobbyRequest(
        UUID gameId,
        UUID hostId
) {}
