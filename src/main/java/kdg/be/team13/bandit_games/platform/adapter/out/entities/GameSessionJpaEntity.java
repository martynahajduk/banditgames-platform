package kdg.be.team13.bandit_games.platform.adapter.out.entities;

import jakarta.persistence.*;
import kdg.be.team13.bandit_games.platform.domain.AiDifficulty;
import kdg.be.team13.bandit_games.platform.domain.MatchType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(schema = "kdg_platform", name = "game_session")
public class GameSessionJpaEntity {

    @Id
    @Column(name = "session_id")
    private UUID sessionId;

    @Enumerated(EnumType.STRING)
    @Column(name = "match_type", nullable = false)
    private MatchType matchType;

    @Enumerated(EnumType.STRING)
    @Column(name = "ai_difficulty")
    private AiDifficulty aiDifficulty;

    @ElementCollection
    @CollectionTable(
            name = "game_session_players",
            schema = "kdg_platform",
            joinColumns = @JoinColumn(name = "session_id")
    )
    @Column(name = "player_id")
    private List<String> players = new ArrayList<>();

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "ended_at")
    private LocalDateTime endedAt;

    private String winner;

    @Column(name = "is_draw")
    private Boolean isDraw;

    @Column(name = "total_moves")
    private Integer totalMoves;

    public GameSessionJpaEntity(UUID sessionId, MatchType matchType, AiDifficulty aiDifficulty, List<String> players, LocalDateTime createdAt,
                                LocalDateTime endedAt, String winner, Boolean isDraw, Integer totalMoves) {
        setSessionId(sessionId);
        setMatchType(matchType);
        setPlayers(players);
        setCreatedAt(createdAt);
        setEndedAt(endedAt);
        setWinner(winner);
        setDraw(isDraw);
        setTotalMoves(totalMoves);
        setAiDifficulty(aiDifficulty);
    }

    public GameSessionJpaEntity() {

    }

    public UUID getSessionId() {
        return sessionId;
    }

    public void setSessionId(UUID sessionId) {
        this.sessionId = sessionId;
    }

    public List<String> getPlayers() {
        return players;
    }

    public void setPlayers(List<String> players) {
        this.players = new ArrayList<>(players);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getEndedAt() {
        return endedAt;
    }

    public void setEndedAt(LocalDateTime endedAt) {
        this.endedAt = endedAt;
    }

    public String  getWinner() {
        return winner;
    }

    public void setWinner(String  winner) {
        this.winner = winner;
    }

    public Boolean getDraw() {
        return isDraw;
    }

    public void setDraw(Boolean draw) {
        isDraw = draw;
    }

    public Integer getTotalMoves() {
        return totalMoves;
    }

    public void setTotalMoves(Integer totalMoves) {
        this.totalMoves = totalMoves;
    }

    public MatchType getMatchType() {
        return matchType;
    }

    public void setMatchType(MatchType matchType) {
        this.matchType = matchType;
    }

    public AiDifficulty getAiDifficulty() {
        return aiDifficulty;
    }

    public void setAiDifficulty(AiDifficulty aiDifficulty) {
        this.aiDifficulty = aiDifficulty;
    }
}

