package kdg.be.team13.bandit_games.game.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "game_session", schema = "kdg_tic_tac_toe")
public class GameSession {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Embedded
    private Board board;

    @Embedded
    private Player currentPlayer;

    @ElementCollection()
    @CollectionTable(name = "session_players",schema = "kdg_tic_tac_toe", joinColumns = @JoinColumn(name = "game_id"))
    private List<Player> players = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private GameStatus status;

    @Transient
    private Outcome outcome;

    @Transient
    private int moveNumber;






    public GameSession(GameStatus status, Board board, List<Player> players, Player currentPlayer) {
        this.status = status;
        this.board = board;
        this.players = players;
        this.currentPlayer = currentPlayer;
    }

    public GameSession() {

    }


    public UUID getId() {
        return id;
    }

    public Board getBoard() {
        return board;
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

    public void setBoard(Board board) {
        this.board = board;
    }

    public void setId(UUID id) {
        this.id = id;
    }



    public void setStatus(GameStatus status) {
        this.status = status;
    }

    public void setOutcome(Outcome outcome) {
        this.outcome = outcome;
    }

    public void setMoveNumber(int moveNumber) {
        this.moveNumber = moveNumber;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }
}
