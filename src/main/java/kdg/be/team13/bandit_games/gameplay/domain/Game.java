package kdg.be.team13.bandit_games.gameplay.domain;

public class Game {
    private GameId gameId;
    private Board board;
    private Player currentPlayer;
    private GameStatus status;
    private Outcome outcome;
    private int moveNumber;

    public Game(GameId gameId, Board board, Player currentPlayer, GameStatus status, Outcome outcome, int moveNumber) {
        this.gameId = gameId;
        this.board = board;
        this.currentPlayer = currentPlayer;
        this.status = status;
        this.outcome = outcome;
        this.moveNumber = moveNumber;
    }

    public GameId getGameId() {
        return gameId;
    }

    public Board getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public GameStatus getStatus() {
        return status;
    }

    public Outcome getOutcome() {
        return outcome;
    }

    public int getMoveNumber() {
        return moveNumber;
    }
}
