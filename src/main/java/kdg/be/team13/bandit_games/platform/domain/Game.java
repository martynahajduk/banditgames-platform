package kdg.be.team13.bandit_games.platform.domain;

import java.util.ArrayList;
import java.util.List;

public class Game {

    private final GameId id;
    private String name;
    private String frontendUrl;
    private String description;
    private String imageUrl;

    private List<Achievement> achievements = new ArrayList<>();

    public Game(GameId id, String name, String description, String imageUrl, List<Achievement> achievements) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.achievements = achievements;
    }

    public Game(GameId id, String name, String description, String frontendUrl, String imageUrl, List<Achievement> achievements) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.frontendUrl = frontendUrl;
        this.imageUrl = imageUrl;
        this.achievements.addAll(achievements);
    }

    public static Game create(String name, String description, String imageUrl) {
        return new Game(
                GameId.newId(),
                name,
                description,
                imageUrl,
                new ArrayList<>()
        );
    }

    public static Game create(GameId id, String name, String description, String frontendUrl, String imageUrl, List<Achievement> achievements) {
        return new Game(
                id,
                name,
                description,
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

    public Achievement getAchievement(String name) {
        return achievements.stream()
                .filter(achievement -> achievement.name().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Achievement with id " + name + " not found"));
    }


    public GameId id() { return id; }
    public String name() { return name; }
    public String description() { return description; }

    public String frontendUrl() {
        return frontendUrl;
    }

    public String imageUrl() {
        return imageUrl;
    }
}
