package kdg.be.team13.bandit_games.game.domain;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import kdg.be.team13.bandit_games.game.domain.enums.AiDifficulty;
import kdg.be.team13.bandit_games.game.domain.enums.Mark;
import kdg.be.team13.bandit_games.game.domain.enums.PlayerType;

import java.util.UUID;

@Embeddable
public class Player {

    private UUID playerId;

    @Enumerated(EnumType.STRING)
    private Mark mark;

    @Enumerated(EnumType.STRING)
    private PlayerType type;

    @Enumerated(EnumType.STRING)
    private AiDifficulty aiDifficulty; // null for humans

    private boolean ai; // redundant but you requested it

    protected Player() {}

    private Player(UUID playerId, Mark mark, PlayerType type, AiDifficulty difficulty, boolean ai) {
        this.playerId = playerId;
        this.mark = mark;
        this.type = type;
        this.aiDifficulty = difficulty;
        this.ai = ai;
    }

    // FACTORY: Human
    public static Player human(UUID userId, Mark mark) {
        return new Player(
                userId,
                mark,
                PlayerType.HUMAN,
                null,
                false
        );
    }

    // FACTORY: AI
    public static Player ai(Mark mark, AiDifficulty difficulty) {
        return new Player(
                UUID.randomUUID(), // AI gets its own UUID
                mark,
                PlayerType.AI,
                difficulty,
                true
        );
    }

    // getters
    public UUID getPlayerId() { return playerId; }
    public Mark getMark() { return mark; }
    public PlayerType getType() { return type; }
    public AiDifficulty getAiDifficulty() { return aiDifficulty; }
    public boolean isAI() { return ai; }
    public boolean isHuman() { return !ai; }

    public void setMark(Mark mark) {
        this.mark = mark;
    }
}
