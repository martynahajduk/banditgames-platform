package kdg.be.team13.bandit_games.platform.port.in.commands;

import java.util.UUID;

public record CreateLobbyCommand(
        UUID hostId,
        UUID gameId
) {}