package kdg.be.team13.bandit_games.platform.port.in.commands;

import kdg.be.team13.bandit_games.common.dto.AchievementDTO;
import java.util.List;
import java.util.UUID;

public record CreateGameCommand(
        UUID registrationId,
        String frontendUrl,
        String pictureUrl,
        List<AchievementDTO> achievements
) {}