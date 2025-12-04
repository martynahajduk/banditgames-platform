package kdg.be.team13.bandit_games.platform.adapter.out.mappers;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.AchievementJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.EarnedAchievementJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
import kdg.be.team13.bandit_games.platform.domain.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class PlayerMapper {

    private static final Logger log = LoggerFactory.getLogger(PlayerMapper.class);

    public Player toDomain(PlayerJpaEntity entity) {
        return new Player(
                PlayerId.of(entity.getId()),
                entity.getName(),
                entity.getSurname(),
                entity.getUsername(),
                entity.getFavouriteGameIds().stream().map(GameId::new).collect(Collectors.toList()),
                entity.getEarnedAchievements().stream().
                        map(achievement -> AchievementId.of(achievement.getAchievement().getId())).collect(Collectors.toList()),
                entity.getFriendIds().stream().map(PlayerId::of).collect(Collectors.toList()),
                entity.getPendingInvitationIds().stream().map(PlayerId::of).collect(Collectors.toList()),
                new ArrayList<>(entity.getLobbyInvitationIds())
        );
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


        entity.setPendingInvitationIds(new ArrayList<>(player.getPendingInvitations().stream().map(PlayerId::value).toList()));
        entity.setLobbyInvitationIds(player.getLobbyInvitations());

        return entity;
    }

    public PlayerJpaEntity toEntity(Player player, List<EarnedAchievementJpaEntity> earnedAchievements) {
        PlayerJpaEntity entity = toEntity(player);
        entity.setEarnedAchievements(earnedAchievements);
        return entity;
    }
}