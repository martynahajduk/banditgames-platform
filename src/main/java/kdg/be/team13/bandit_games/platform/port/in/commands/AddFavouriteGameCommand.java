package kdg.be.team13.bandit_games.platform.port.in.commands;

import java.util.UUID;

public record AddFavouriteGameCommand (
    UUID playerId,
    UUID gameId
) {}
