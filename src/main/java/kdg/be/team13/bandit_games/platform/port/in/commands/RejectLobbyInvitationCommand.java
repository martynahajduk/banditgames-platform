package kdg.be.team13.bandit_games.platform.port.in.commands;

import org.springframework.util.Assert;

import java.util.UUID;

public record RejectLobbyInvitationCommand(UUID lobbyId,
                                           UUID playerId) {

    public RejectLobbyInvitationCommand(final String lobbyId, final String playerId) {
        this(UUID.fromString(lobbyId), UUID.fromString(playerId));

        Assert.notNull(lobbyId, "gameSessionId must not be null");
        Assert.notNull(playerId, "playerId must not be null");
    }
}
