package kdg.be.team13.bandit_games.platform.port.in.commands;

import kdg.be.team13.bandit_games.platform.port.in.dto.AchievementDTO;
import kdg.be.team13.bandit_games.platform.domain.Achievement;
import kdg.be.team13.bandit_games.platform.domain.AchievementId;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import org.springframework.util.Assert;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

public record CreateGameCommand(
        UUID registrationId,
        String name,
        String description,
        String frontendUrl,
        String pictureUrl,
        List<Achievement> achievements
) {

    public CreateGameCommand(
            String registrationId,
            String name,
            String description,
            String frontendUrl,
            String pictureUrl,
            List<AchievementDTO> achievementDTOs
    ) {
        this(
                validateAndParseId(registrationId),
                name,
                description,
                frontendUrl,
                pictureUrl,
                mapAchievements(registrationId, achievementDTOs)
        );

        Assert.hasText(name, "Name must not be empty");
        Assert.hasText(description, "Description must not be empty");
        Assert.hasText(frontendUrl, "Frontend URL must not be empty");
        Assert.hasText(pictureUrl, "Picture URL must not be empty");
    }

    private static UUID validateAndParseId(String registrationId) {
        Assert.hasText(registrationId, "Registration ID must not be null or empty");
        return UUID.fromString(registrationId);
    }

    private static List<Achievement> mapAchievements(
            String registrationId,
            List<AchievementDTO> achievementDTOs
    ) {
        Assert.notNull(achievementDTOs, "Achievements list must not be null");
        Assert.notEmpty(achievementDTOs, "Achievements list must not be empty");

        UUID gameUUID = UUID.fromString(registrationId);

        return achievementDTOs.stream()
                .map(dto -> new Achievement(
                        AchievementId.newId(),
                        GameId.of(gameUUID),
                        dto.code(),
                        dto.description()
                ))
                .toList();
    }
}