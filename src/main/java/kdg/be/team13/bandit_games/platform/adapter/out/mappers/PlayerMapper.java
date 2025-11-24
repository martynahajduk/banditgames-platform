package kdg.be.team13.bandit_games.platform.adapter.out.mappers;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
import kdg.be.team13.bandit_games.platform.domain.AchievementId;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class PlayerMapper {

    private static final Logger log = LoggerFactory.getLogger(PlayerMapper.class);

    public Player toDomain(PlayerJpaEntity entity) {
         Player player = new Player(
                PlayerId.of(entity.getId()),
                 entity.getUsername(),
                 entity.getSurname(),
                 entity.getName()
        );
        player.getFriends().addAll(entity.getFriendIds());

        entity.getFavouriteGameIds().forEach(gameId ->
                player.getFavouriteGames().add(new GameId(gameId))
        );
        entity.getAchievementIds().forEach(achId ->
                player.getFavouriteAchievements().add(new AchievementId(achId))
        );
        log.error("entity pending invitation ids: {}", entity.getPendingInvitationIds());

        player.getPendingInvitations().addAll(entity.getPendingInvitationIds());

        log.error("player pending invitation ids: {}", player.getPendingInvitations());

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
                player.getFriends()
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
                player.getPendingInvitations()
        );

        return entity;
    }

}
