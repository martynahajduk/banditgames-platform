package kdg.be.team13.bandit_games.game.domain;

import jakarta.persistence.*;
import kdg.be.team13.bandit_games.game.domain.enums.GameStatus;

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

    @ManyToOne
    @JoinColumn(name = "current_player_id")
    private Player currentPlayer;

    @OneToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "game_id")
    private List<Player> players = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private GameStatus status;



    @OneToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "game_session_id")
    private List<Outcome> outcomes = new ArrayList<>();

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

    public List<Outcome> getOutcomes() {
        return outcomes;
    }

    public void setOutcomes(List<Outcome> outcomes) {
        this.outcomes = outcomes;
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
