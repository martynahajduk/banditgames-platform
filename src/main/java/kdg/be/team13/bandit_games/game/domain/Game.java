package kdg.be.team13.bandit_games.game.domain;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "internal_game")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;  // Changed from GameId to UUID

    @Embedded
    private Board board;

    @Enumerated(EnumType.STRING)
    private Player currentPlayer;

    @Enumerated(EnumType.STRING)
    private GameStatus status;

    @Embedded
    private Outcome outcome;

    private int moveNumber;

    // Required no-arg constructor for JPA
    protected Game() {
    }

    public Game(UUID id, Board board, Player currentPlayer, GameStatus status, Outcome outcome, int moveNumber) {
        this.id = id;
        this.board = board;
        this.currentPlayer = currentPlayer;
        this.status = status;
        this.outcome = outcome;
        this.moveNumber = moveNumber;
    }

    // Getters
    public UUID getId() {
        return id;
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