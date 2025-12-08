package kdg.be.team13.bandit_games.platform.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GameSession {

    private final GameSessionId id;

    private final MatchType matchType;

    private List<PlayerId> players;

    private LocalDateTime createdAt;

    private LocalDateTime endedAt;

    private PlayerId winner;

    private boolean isDraw;

    private Integer totalMoves;

    public GameSession(GameSessionId id,
                       MatchType matchType,
                       List<PlayerId> players,
                       LocalDateTime createdAt,
                       LocalDateTime endedAt,
                       PlayerId winner,
                       boolean isDraw,
                       Integer totalMoves) {

        this.id = id;
        this.matchType = matchType;
        this.players = new ArrayList<>(players);
        this.createdAt = createdAt;
        this.endedAt = endedAt;
        this.winner = winner;
        applyDraw(isDraw);
        this.totalMoves = totalMoves;
    }

    public static GameSession create(UUID id, MatchType matchType, List<UUID> players, LocalDateTime createdAt,
                                     LocalDateTime endedAt, UUID winner, boolean isDraw, Integer totalMoves) {
        PlayerId winnerId = winner != null ? PlayerId.of(winner) : null;

        return new GameSession(GameSessionId.of(id), matchType,
                players.stream().map(PlayerId::of).toList(),
                createdAt, endedAt, winnerId, isDraw, totalMoves);
    }

    public GameSessionId id() {
        return id;
    }

    public List<PlayerId> getPlayers() {
        return players;
    }

    public LocalDateTime createdAt() {
        return createdAt;
    }

    public PlayerId getWinner() {
        return winner;
    }

    public LocalDateTime endedAt() {
        return endedAt;
    }

    public boolean draw() {
        return isDraw;
    }

    public Integer getTotalMoves() {
        return totalMoves;
    }

    public MatchType getMatchType() {
        return matchType;
    }

    public void updatePlayers(List<UUID> players){
        this.players = new ArrayList<>(players.stream().map(PlayerId::of).toList());
    }

    private void applyDraw(boolean isDraw){
        this.isDraw = isDraw;
    }

    private void assignWinner(UUID winner){
        this.winner = PlayerId.of(winner);
    }

    public void end(UUID winner, boolean isDraw, LocalDateTime endedAt, Integer totalMoves){
        applyDraw(isDraw);
        assignWinner(winner);
        this.endedAt = endedAt;
        this.totalMoves = totalMoves;
    }

}
