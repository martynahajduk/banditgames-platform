package kdg.be.team13.bandit_games.platform.domain;

public enum AiDifficulty
{
    EASY,
    MEDIUM,
    HARD,
    NONE,
    ADAPTIVE;

    public static AiDifficulty safeParse(String value) {
        if (value == null) return null;
        value = value.trim();
        if (value.isEmpty()) return null;

        try {
            return AiDifficulty.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }
}
