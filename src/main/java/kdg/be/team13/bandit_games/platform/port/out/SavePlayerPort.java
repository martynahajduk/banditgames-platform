package kdg.be.team13.bandit_games.platform.port.out;

import kdg.be.team13.bandit_games.platform.domain.Achievement;
import kdg.be.team13.bandit_games.platform.domain.Player;

import java.time.LocalDateTime;
import java.util.Map;

public interface SavePlayerPort {
    void save(Player player);

    void saveWithAchievements(Player player, Map<Achievement, LocalDateTime> achievements);
}
