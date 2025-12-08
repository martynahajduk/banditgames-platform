package kdg.be.team13.bandit_games.platform.exceptions;

public class GameSessionNotFoundException extends RuntimeException {
    public GameSessionNotFoundException(String message) {
        super(message);
    }
}
