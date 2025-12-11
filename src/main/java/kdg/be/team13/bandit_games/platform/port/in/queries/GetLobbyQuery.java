package kdg.be.team13.bandit_games.platform.port.in.queries;

import org.springframework.util.Assert;

import java.util.UUID;

public record GetLobbyQuery(UUID lobbyId) {

    public GetLobbyQuery(String lobbyId) {
        this(UUID.fromString(lobbyId));

        Assert.notNull(lobbyId, "lobbyId must not be null");
    }
}
