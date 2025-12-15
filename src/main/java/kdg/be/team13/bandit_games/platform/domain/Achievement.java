package kdg.be.team13.bandit_games.platform.domain;

public class Achievement {
    private final AchievementId id;
    private String name;
    private String description;
    private GameId gameId;

    public Achievement(AchievementId id, GameId gameId, String name, String description) {
        this.id = id;
        this.gameId = gameId;
        this.name = name;
        this.description = description;
    }

    public static Achievement create(String name, String description, GameId gameId) {
        return new Achievement(AchievementId.newId(), gameId ,name, description);
    }

    public AchievementId id() { return id; }
    public String name() { return name; }
    public String description() { return description; }
    public GameId gameId() { return gameId; }
}
