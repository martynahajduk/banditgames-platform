package kdg.be.team13.bandit_games.platform.domain;

import org.springframework.util.Assert;

import java.util.Objects;
import java.util.UUID;

public record PlayerId(UUID value) {
    public PlayerId {
        Assert.notNull(value, "player id cannot be null");
    }

    public static PlayerId newId() {
        return new PlayerId(UUID.randomUUID());
    }

    public static PlayerId of(UUID value) {
        return new PlayerId(value);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PlayerId playerId = (PlayerId) o;
        return Objects.equals(value, playerId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
