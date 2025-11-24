package kdg.be.team13.bandit_games.platform.port.in;

public interface PlayerOnLogicUseCase {
    record Result(String playerId, String username, boolean created) {}
    Result ensurePresent(String provider, String externalSubject, String usernameClaim);
}
