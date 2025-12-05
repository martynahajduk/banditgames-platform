package kdg.be.team13.bandit_games.platform.adapter.in.requests;


import kdg.be.team13.bandit_games.platform.port.in.dto.AchievementDTO;

import java.time.LocalDateTime;
import java.util.List;

public record CreateGameRequest(String registrationId, String name,
                                String description, String frontendUrl, String pictureUrl,
                                List<AchievementDTO> achievements,
                                String messageType, LocalDateTime timestamp) {}
