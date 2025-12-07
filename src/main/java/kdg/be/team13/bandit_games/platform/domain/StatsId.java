package kdg.be.team13.bandit_games.platform.domain;

import java.util.UUID;

public record StatsId(UUID id) {

    public static final StatsId of(UUID id) {
        return new StatsId(id);
    }
}
