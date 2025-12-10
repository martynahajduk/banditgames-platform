package kdg.be.team13.bandit_games.platform.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GameSession {

    private final GameSessionId id;

    private final MatchType matchType;

    private final AiDifficulty aiDifficulty;

    private List<String> players;

    private LocalDateTime createdAt;

    private LocalDateTime endedAt;

    private String winner;

    private boolean isDraw;

    private Integer totalMoves;

    public GameSession(GameSessionId id,
                       MatchType matchType,
                       AiDifficulty aiDifficulty,
                       List<String> players,
                       LocalDateTime createdAt,
                       LocalDateTime endedAt,
                       String  winner,
                       boolean isDraw,
                       Integer totalMoves) {

        this.id = id;
        this.matchType = matchType;
        this.aiDifficulty = aiDifficulty;
        this.players = new ArrayList<>(players);
        this.createdAt = createdAt;
        this.endedAt = endedAt;
        this.winner = winner;
        applyDraw(isDraw);
        this.totalMoves = totalMoves;
    }

    public static GameSession create(UUID id, MatchType matchType, AiDifficulty aiDifficulty, List<String> players, LocalDateTime createdAt,
                                     LocalDateTime endedAt, String winner, boolean isDraw, Integer totalMoves) {

        return new GameSession(GameSessionId.of(id), matchType,aiDifficulty,
                players,
                createdAt, endedAt, winner, isDraw, totalMoves);
    }

    public GameSessionId id() {
        return id;
    }

    public List<String> getPlayers() {
        return players;
    }

    public LocalDateTime createdAt() {
        return createdAt;
    }

    public String getWinner() {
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

    public AiDifficulty getAiDifficulty() {
        return aiDifficulty;
    }

    public void updatePlayers(List<String> players){
        this.players = new ArrayList<>(players);
    }

    private void applyDraw(boolean isDraw){
        this.isDraw = isDraw;
    }

    private void assignWinner(String winner){
        this.winner = winner;
    }

    public void end(String winner, boolean isDraw, LocalDateTime endedAt, Integer totalMoves){
        applyDraw(isDraw);
        assignWinner(winner);
        this.endedAt = endedAt;
        this.totalMoves = totalMoves;
    }

}
