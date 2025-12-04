package kdg.be.team13.bandit_games.platform.port.out;

import kdg.be.team13.bandit_games.platform.domain.Player;

public interface SavePlayerPort {
    void save(Player player);

    void saveWithAchievements(Player player);
}
