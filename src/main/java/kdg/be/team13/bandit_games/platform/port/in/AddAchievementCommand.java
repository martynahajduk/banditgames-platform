package kdg.be.team13.bandit_games.platform.port.in;

import java.util.UUID;

public record AddAchievementCommand(
        UUID gameId,
        String name,
        String description
) {}