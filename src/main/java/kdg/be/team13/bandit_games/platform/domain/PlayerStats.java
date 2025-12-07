package kdg.be.team13.bandit_games.platform.domain;

import java.util.UUID;

public class PlayerStats {

    private final StatsId id;
    private final PlayerId playerId;
    private final MatchType matchType;
    private Integer gamesPlayed;
    private Integer wins;
    private Integer losses;
    private Integer draws;

    public PlayerStats(StatsId id, PlayerId playerId, MatchType matchType) {
        this.id = id;
        this.playerId = playerId;
        this.matchType = matchType;
        this.gamesPlayed = 0;
        this.wins = 0;
        this.losses = 0;
        this.draws = 0;
    }

    public PlayerStats(StatsId id, PlayerId playerId, MatchType matchType,
                       Integer gamesPlayed, Integer wins, Integer losses, Integer draws) {
        this.id = id;
        this.playerId = playerId;
        this.matchType = matchType;
        this.gamesPlayed = gamesPlayed == null ? 0 : gamesPlayed;
        this.wins = wins == null ? 0 : wins;
        this.losses = losses == null ? 0 : losses;
        this.draws = draws == null ? 0 : draws;
    }

    public static PlayerStats create(PlayerId playerId, MatchType matchType) {
        return new PlayerStats(StatsId.of(UUID.randomUUID()), playerId, matchType);
    }

    public static PlayerStats create(StatsId id, PlayerId playerId, MatchType matchType,
                                            Integer gamesPlayed, Integer wins, Integer losses, Integer draws) {
        return new PlayerStats(id, playerId, matchType, gamesPlayed, wins, losses, draws);
    }

    public void recordWin() {
        gamesPlayed++;
        wins++;
    }

    public void recordLoss() {
        gamesPlayed++;
        losses++;
    }

    public void recordDraw() {
        gamesPlayed++;
        draws++;
    }

    public Double winRate() {
        return gamesPlayed == 0 ? 0 :
                (double) wins / gamesPlayed;
    }

    public StatsId id() {
        return id;
    }

    public PlayerId getPlayerId() {
        return playerId;
    }

    public MatchType getMatchType() {
        return matchType;
    }

    public Integer gamesPlayed() {
        return gamesPlayed;
    }
    public Integer wins() {return wins;}
    public Integer losses() {return losses;}
    public Integer draws() {return draws;}
}