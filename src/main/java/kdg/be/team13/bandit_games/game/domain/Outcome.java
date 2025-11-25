package kdg.be.team13.bandit_games.game.domain;


import jakarta.persistence.*;
import kdg.be.team13.bandit_games.game.domain.enums.GameResult;

import java.util.UUID;

@Entity
@Table(name="game_outcome",schema = "kdg_tic_tac_toe")
public class Outcome {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    private GameResult result;

    @ManyToOne
    @JoinColumn(name = "playerId")
    private Player player_outcome; // null if draw or none


    public Outcome(GameResult result, Player player_outcome) {

        this.result = result;
        this.player_outcome = player_outcome;
    }

    public Outcome() {

    }

    public GameResult getResult() {
        return result;
    }

    public Player getPlayer_outcome() {
        return player_outcome;
    }
}
