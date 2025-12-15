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
    public CreateGameCommand(String registrationId, String name, String description,
                             String frontendUrl, String pictureUrl,
                             List<AchievementDTO> achievementDTOs) {
        this(UUID.fromString(registrationId), name, description, frontendUrl, pictureUrl, Collections.emptyList());
        UUID gameUUID = UUID.fromString(registrationId);

        final List<Achievement> achievements= achievementDTOs.stream()
                .map(dto -> new Achievement(AchievementId.newId(), GameId.of(gameUUID),dto.code(), dto.description()))
                .toList();

        Assert.notNull(registrationId, "Registration ID must not be null");
        Assert.hasText(name, "Name must not be empty");
        Assert.hasText(description, "Description must not be empty");
        Assert.hasText(frontendUrl, "Frontend URL must not be empty");
        Assert.hasText(pictureUrl, "Picture URL must not be empty");
        Assert.notNull(achievements, "Achievements list must not be null");
        Assert.notEmpty(achievements, "Achievements list must not be empty");
    }
}