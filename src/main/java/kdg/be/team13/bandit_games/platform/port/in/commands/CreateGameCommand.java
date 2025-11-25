package kdg.be.team13.bandit_games.platform.port.in.commands;

public record CreateGameCommand(
        String name,
        String description,
        String imageUrl
) {}