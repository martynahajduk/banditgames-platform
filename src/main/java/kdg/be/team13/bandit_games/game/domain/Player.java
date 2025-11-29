package kdg.be.team13.bandit_games.game.domain;

import jakarta.persistence.*;
import kdg.be.team13.bandit_games.game.domain.enums.AiDifficulty;
import kdg.be.team13.bandit_games.game.domain.enums.Mark;
import kdg.be.team13.bandit_games.game.domain.enums.PlayerType;

import java.util.UUID;

@Entity
@Table(name = "session_players", schema = "kdg_tic_tac_toe")
public class Player {

    @Id
    private UUID playerId;

    @Enumerated(EnumType.STRING)
    private Mark mark;

    @Enumerated(EnumType.STRING)
    private PlayerType type;

    @Enumerated(EnumType.STRING)
    private AiDifficulty aiDifficulty; // null for humans


    protected Player() {}

    private Player(UUID playerId, Mark mark, PlayerType type, AiDifficulty difficulty) {
        this.playerId = playerId;
        this.mark = mark;
        this.type = type;
        this.aiDifficulty = difficulty;
    }

    // FACTORY: Human
    public static Player human(UUID userId, Mark mark) {
        return new Player(
                userId,
                mark,
                PlayerType.HUMAN,
                null
        );
    }

    // FACTORY: AI
    public static Player ai(Mark mark, AiDifficulty difficulty) {
        return new Player(
                UUID.randomUUID(), // AI gets its own UUID
                mark,
                PlayerType.AI,
                difficulty
        );
    }

    // getters
    public UUID getPlayerId() { return playerId; }
    public Mark getMark() { return mark; }
    public PlayerType getType() { return type; }
    public AiDifficulty getAiDifficulty() { return aiDifficulty; }

    public void setMark(Mark mark) {
        this.mark = mark;
    }
}
