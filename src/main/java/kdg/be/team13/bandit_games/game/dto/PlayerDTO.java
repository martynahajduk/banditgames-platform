package kdg.be.team13.bandit_games.game.dto;

import kdg.be.team13.bandit_games.game.domain.Player;

public record PlayerDTO(String mark){

    public static PlayerDTO from(final Player player){
        return new PlayerDTO(player.getMark().name());
    }

}
