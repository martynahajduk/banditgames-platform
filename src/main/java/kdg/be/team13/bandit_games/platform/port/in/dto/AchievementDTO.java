package kdg.be.team13.bandit_games.platform.port.in.dto;

import kdg.be.team13.bandit_games.platform.domain.Achievement;

public record AchievementDTO(String code, String description) {

    public static AchievementDTO from(final Achievement achievement) {
        return new AchievementDTO(
                achievement.name(),
                achievement.description()
        );
    }
}
