package kdg.be.team13.bandit_games.acl.chess.messages;

import kdg.be.team13.bandit_games.platform.port.in.dto.AchievementDTO;
import java.time.LocalDateTime;
import java.util.List;

public record ChessExternalGameRegisteredMessage(
        String registrationId,
        String frontendUrl,
        String pictureUrl,
        List<AchievementDTO> availableAchievements,
        String messageType,
        LocalDateTime timestamp
) implements ChessExternalMessage {}
