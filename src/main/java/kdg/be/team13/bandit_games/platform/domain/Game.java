package kdg.be.team13.bandit_games.platform.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Game {

    private final GameId id;
    private String name;
    private String frontendUrl;
    private String imageUrl;

    private List<Achievement> achievements;

    public Game(GameId id, String name, String frontendUrl, String imageUrl, List<Achievement> achievements) {
        this.id = id;
        this.name = name;
        this.frontendUrl = frontendUrl;
        this.imageUrl = imageUrl;
        this.achievements = achievements;
    }

    public static Game create(String name, String frontendUrl, String imageUrl) {
        return new Game(
                GameId.newId(),
                name,
                frontendUrl,
                imageUrl,
                new ArrayList<>()
        );
    }

    public static Game create(UUID id, String frontendUrl, String imageUrl, List<Achievement> achievements) {
        return new Game(
                GameId.of(id),
                "NONE",
                frontendUrl,
                imageUrl,
                new ArrayList<>(achievements)
        );
    }

    public void addAchievement(Achievement achievement) {
        achievements.add(achievement);
    }

    public List<Achievement> achievements() {
        return List.copyOf(achievements);
    }

    public GameId id() { return id; }
    public String name() { return name; }
    public String frontendUrl() { return frontendUrl; }

    public String imageUrl() {
        return imageUrl;
    }
}
