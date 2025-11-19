package kdg.be.team13.bandit_games.platform.domain;

import java.util.UUID;

public record PlayerId(UUID value) {
    public PlayerId {
        if (value == null) {
            throw new IllegalArgumentException("DishId cannot be null");
        }
    }

    public static PlayerId newId() {
        return new PlayerId(UUID.randomUUID());
    }

    public static PlayerId of(String value) {
        return new PlayerId(UUID.fromString(value));
    }
}
