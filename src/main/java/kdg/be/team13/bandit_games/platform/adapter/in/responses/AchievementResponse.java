package kdg.be.team13.bandit_games.platform.adapter.in.responses;

import kdg.be.team13.bandit_games.platform.domain.Achievement;

public record AchievementResponse(
        String name,
        String description,
        String gameName
) {
    public static AchievementResponse from(final Achievement achievement,
                                           final String gameName) {
        return new AchievementResponse(
                achievement.name(),
                achievement.description(),
                gameName
        );
    }
}
