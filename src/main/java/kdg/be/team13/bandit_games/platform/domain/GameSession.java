package kdg.be.team13.bandit_games.platform.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GameSession {

    private final GameSessionId id;

    private List<PlayerId> players;

    private LocalDateTime createdAt;

    private LocalDateTime endedAt;

    private UUID winner;

    private boolean isDraw;

    private Integer totalMoves;

    public GameSession(GameSessionId id,
                       List<PlayerId> players,
                       LocalDateTime createdAt) {

        this.id = id;
        this.players = new ArrayList<>(players);
        this.createdAt = createdAt;
    }
}
