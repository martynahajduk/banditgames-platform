package kdg.be.team13.bandit_games.platform.adapter.out;

import kdg.be.team13.bandit_games.platform.domain.AchievementId;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class PlayerMapper {
    public Player toDomain(PlayerJpaEntity entity) {
         Player player = new Player(
                new PlayerId(entity.getId()),
                entity.getName(),
                entity.getSurname(),
                entity.getUsername()
        );
        entity.getFriendIds().forEach(friendId ->
                player.getFriends().add(new PlayerId(friendId))
        );
        entity.getFavouriteGameIds().forEach(gameId ->
                player.getFavouriteGames().add(new GameId(gameId))
        );
        entity.getAchievementIds().forEach(achId ->
                player.getFavouriteAchievements().add(new AchievementId(achId))
        );
        entity.getPendingInvitationIds().forEach(senderId ->
                player.getPendingInvitations().add(new PlayerId(senderId))
        );

        return player;
    }

    public PlayerJpaEntity toEntity(Player player) {
        PlayerJpaEntity entity = new PlayerJpaEntity(
                player.getId().value(),
                player.getName(),
                player.getSurname(),
                player.getUsername()
        );
        entity.setFriendIds(
                player.getFriends().stream()
                        .map(PlayerId::value)
                        .collect(Collectors.toList())
        );
        entity.setFavouriteGameIds(
                player.getFavouriteGames().stream()
                        .map(GameId::uuid)
                        .collect(Collectors.toList())
        );
        entity.setAchievementIds(
                player.getFavouriteAchievements().stream()
                        .map(AchievementId::uuid)
                        .collect(Collectors.toList())
        );
        entity.setPendingInvitationIds(
                player.getPendingInvitations().stream()
                        .map(PlayerId::value)
                        .collect(Collectors.toList())
        );

        return entity;
    }

}
