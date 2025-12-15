package kdg.be.team13.bandit_games.platform.adapter.in.responses;

import kdg.be.team13.bandit_games.platform.domain.PlayerStats;

public record PlayerStatsResponse(String matchType,Integer gamesPlayed, String winRate,
        Integer losses, Integer draws) {

    public static PlayerStatsResponse from(final PlayerStats stats){
        String winrate = stats.gamesPlayed() == 0 ? "0,00%" :
                String.format("%.2f%%", (stats.wins() * 100.0) / stats.gamesPlayed());
        return new PlayerStatsResponse(
                stats.getMatchType().name(),
                stats.gamesPlayed(),
                winrate,
                stats.losses(),
                stats.draws()
        );
    }
}
