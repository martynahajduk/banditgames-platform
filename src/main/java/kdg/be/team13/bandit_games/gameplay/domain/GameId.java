package kdg.be.team13.bandit_games.gameplay.domain;

import java.util.UUID;

public record GameId(UUID uuid) {

    public static GameId createId() {
        return new GameId(UUID.randomUUID());
    }


}
