package kdg.be.team13.bandit_games.platform.domain;

import java.util.UUID;

public record ExternalReference(UUID id) {
    public ExternalReference {
        if (id == null) throw new IllegalArgumentException("External reference required");
    }
    public static ExternalReference fromString(String s) {
        return new ExternalReference(UUID.fromString(s));
    }
}

