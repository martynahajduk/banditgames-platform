package kdg.be.team13.bandit_games.platform.adapter.in.responses;

import kdg.be.team13.bandit_games.platform.domain.Player;

public record PlayerDto(
        String id,
        String username,
        String fullName
) {
    public static PlayerDto fromDomain(Player player) {
        return new PlayerDto(
                player.getId().value().toString(),
                player.getUsername(),
                player.getName() + " " + player.getSurname()
        );
    }
}
