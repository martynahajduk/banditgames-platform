package kdg.be.team13.bandit_games.platform.port.in;

public record GetPendingInvitationsQuery(String playerId) {
    public GetPendingInvitationsQuery {
        if (playerId == null || playerId.isBlank()) {
            throw new IllegalArgumentException("PlayerId cannot be empty");
        }
    }
}