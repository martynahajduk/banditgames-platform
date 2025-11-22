package kdg.be.team13.bandit_games.game.domain;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.util.UUID;


@Embeddable
public class Player {

    private UUID playerId;

    @Enumerated(EnumType.STRING)
    private Mark mark;

    public Player(UUID playerId, Mark mark) {
        this.playerId = playerId;
        this.mark = mark;
    }

    public Player() {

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
