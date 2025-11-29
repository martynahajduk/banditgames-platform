package kdg.be.team13.bandit_games.platform.adapter.out.mappers;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
import kdg.be.team13.bandit_games.platform.domain.AchievementId;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Component
public class PlayerMapper {

    private static final Logger log = LoggerFactory.getLogger(PlayerMapper.class);

    public Player toDomain(PlayerJpaEntity entity) {
        Player player = new Player(
                PlayerId.of(entity.getId()),
                entity.getUsername(),
                entity.getSurname(),
                entity.getName(),
                entity.getFavouriteGameIds().stream().map(GameId::new).toList(),
                entity.getAchievementIds().stream().map(AchievementId::new).toList(),
                entity.getFriendIds().stream().map(PlayerId::of).toList(),
                entity.getPendingInvitationIds().stream().map(PlayerId::of).toList(),
                entity.getLobbyInvitationIds()
        );

        return player;
    }

    public PlayerJpaEntity toEntity(Player player) {
        log.error("MAPPER toEntity - player pending invitations: {}", player.getPendingInvitations());

        PlayerJpaEntity entity = new PlayerJpaEntity(
                player.getId().value(),
                player.getName(),
                player.getSurname(),
                player.getUsername()
        );

        entity.setFriendIds(new ArrayList<>(player.getFriends().stream().map(PlayerId::value).toList()));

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

        entity.setPendingInvitationIds(new ArrayList<>(player.getPendingInvitations().stream().map(PlayerId::value).toList()));
        entity.setLobbyInvitationIds(player.getLobbyInvitations());
        log.error("MAPPER toEntity - entity pending invitations: {}", entity.getPendingInvitationIds());

        return entity;
    }
}