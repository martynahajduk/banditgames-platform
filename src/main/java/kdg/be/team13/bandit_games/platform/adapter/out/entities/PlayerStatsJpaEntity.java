package kdg.be.team13.bandit_games.platform.adapter.out.entities;

import jakarta.persistence.*;
import kdg.be.team13.bandit_games.platform.domain.MatchType;
import java.util.UUID;

@Entity
@Table(schema = "kdg_platform", name = "player_stats")
public class PlayerStatsJpaEntity {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "player_id", nullable = false)
    private UUID playerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "match_type", nullable = false)
    private MatchType matchType;

    @Column(name = "games_played", nullable = false)
    private Integer gamesPlayed = 0;

    @Column(name = "wins", nullable = false)
    private Integer wins = 0;

    @Column(name = "losses", nullable = false)
    private Integer losses = 0;

    @Column(name = "draws", nullable = false)
    private Integer draws = 0;

    public PlayerStatsJpaEntity() { }

    public PlayerStatsJpaEntity(UUID id, UUID playerId, MatchType matchType,
                                Integer gamesPlayed, Integer wins, Integer losses, Integer draws) {
        this.id = id;
        this.playerId = playerId;
        this.matchType = matchType;
        this.gamesPlayed = gamesPlayed == null ? 0 : gamesPlayed;
        this.wins = wins == null ? 0 : wins;
        this.losses = losses == null ? 0 : losses;
        this.draws = draws == null ? 0 : draws;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public void setPlayerId(UUID playerUuid) {
        this.playerId = playerUuid;
    }

    public MatchType getMatchType() {
        return matchType;
    }

    public void setMatchType(MatchType matchType) {
        this.matchType = matchType;
    }

    public Integer getGamesPlayed() {
        return gamesPlayed;
    }

    public void setGamesPlayed(Integer gamesPlayed) {
        this.gamesPlayed = gamesPlayed;
    }

    public Integer getWins() {
        return wins;
    }

    public void setWins(Integer wins) {
        this.wins = wins;
    }

    public Integer getLosses() {
        return losses;
    }

    public void setLosses(Integer losses) {
        this.losses = losses;
    }

    public Integer getDraws() {
        return draws;
    }

    public void setDraws(Integer draws) {
        this.draws = draws;
    }
}
