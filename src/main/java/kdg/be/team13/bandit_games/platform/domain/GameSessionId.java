package kdg.be.team13.bandit_games.platform.domain;

import java.util.UUID;

public record GameSessionId(UUID id) {

    private static GameSessionId of(final UUID id){
        return new GameSessionId(id);
    }
}
