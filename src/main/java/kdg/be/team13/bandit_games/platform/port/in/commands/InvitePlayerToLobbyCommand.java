package kdg.be.team13.bandit_games.platform.port.in.commands;

import org.springframework.util.Assert;

import java.util.UUID;

public record InvitePlayerToLobbyCommand(
        UUID lobbyId,
        UUID hostId,
        UUID friendId
) {
    public InvitePlayerToLobbyCommand(final String lobbyId, final String hostId, final String friendId) {
        this(UUID.fromString(lobbyId), UUID.fromString(hostId), UUID.fromString(friendId));
        Assert.notNull(lobbyId, "Lobby id must not be null");
        Assert.notNull(hostId, "Host id must not be null");
        Assert.notNull(friendId, "Friend id must not be null");
    }
}
