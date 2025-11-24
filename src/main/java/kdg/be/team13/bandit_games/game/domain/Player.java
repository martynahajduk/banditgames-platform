package kdg.be.team13.bandit_games.game.domain;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Embeddable
public class Player {

    private UUID playerId;

    @Enumerated(EnumType.STRING)
    private Mark mark;

    protected Player() {}

    public Player(UUID playerId, Mark mark) {
        this.playerId = playerId;   // null → AI
        this.mark = mark;
    }

    public boolean isAI() {
        return playerId == null;
    }

    public static Player ai(Mark mark) {
        return new Player(null, mark);
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public void setPlayerId(UUID playerId) {
        this.playerId = playerId;
    }

    public Mark getMark() {
        return mark;
    }

    public void setMark(Mark mark) {
        this.mark = mark;
    }
}
