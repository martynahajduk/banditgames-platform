package kdg.be.team13.bandit_games.acl.chess.adapter.in.messages;

import kdg.be.team13.bandit_games.platform.port.in.dto.AchievementDTO;
import java.time.LocalDateTime;
import java.util.List;

public record ExternalGameRegisteredMessage(
        String registrationId,
        String frontendUrl,
        String pictureUrl,
        List<AchievementDTO> availableAchievements,
        String messageType,
        LocalDateTime timestamp
) {}
