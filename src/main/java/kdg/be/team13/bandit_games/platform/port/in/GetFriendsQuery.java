package kdg.be.team13.bandit_games.platform.port.in;

public record GetFriendsQuery(String playerId) {
    public GetFriendsQuery {
        if (playerId == null || playerId.isBlank()) {
            throw new IllegalArgumentException("PlayerId cannot be empty");
        }
    }
}