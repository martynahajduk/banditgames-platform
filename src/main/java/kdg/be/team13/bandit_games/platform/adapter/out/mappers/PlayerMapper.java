package kdg.be.team13.bandit_games.platform.adapter.out.mappers;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.AchievementJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.EarnedAchievementJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerStatsJpaEntity;
import kdg.be.team13.bandit_games.platform.domain.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class PlayerMapper {


    public Player toDomain(PlayerJpaEntity entity) {
        if (entity == null) return null;

        List<PlayerStats> stats = entity.getStats() == null ? List.of() :
                entity.getStats().stream()
                        .map(this::toDomainStats)
                        .collect(Collectors.toList());

        Map<AchievementId, LocalDateTime> achievements = entity.getEarnedAchievements().stream()
                .collect(Collectors.toMap(
                        earned -> AchievementId.of(earned.getAchievement().getId()),
                        EarnedAchievementJpaEntity::getEarnedAt
                ));

        return new Player(
                PlayerId.of(entity.getId()),
                entity.getName(),
                entity.getSurname(),
                entity.getUsername(),
                entity.getFavouriteGameIds().stream().map(GameId::new).collect(Collectors.toList()),
                achievements,
                entity.getFriendIds().stream().map(PlayerId::of).collect(Collectors.toList()),
                entity.getPendingInvitationIds().stream().map(PlayerId::of).collect(Collectors.toList()),
                new ArrayList<>(entity.getLobbyInvitationIds()),
                stats
        );

    }

    public PlayerJpaEntity toEntity(Player player) {
        if (player == null) return null;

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

        List<PlayerStatsJpaEntity> statsEntities = player.getStats() == null ? List.of() :
                player.getStats().stream()
                        .map(this::toJpaStats)
                        .collect(Collectors.toList());

        entity.setStats(statsEntities);

        return entity;
    }

    public PlayerJpaEntity toEntity(Player player, Map<Achievement, LocalDateTime> achievements) {
        PlayerJpaEntity entity = toEntity(player);

        List<EarnedAchievementJpaEntity> earnedAchievements = achievements.entrySet().stream()
                .map(entry -> new EarnedAchievementJpaEntity(
                        UUID.randomUUID(),
                        entity,
                        new AchievementJpaEntity(
                                entry.getKey().id().uuid(),
                                entry.getKey().gameId().uuid(),
                                entry.getKey().name(),
                                entry.getKey().description()
                        ),
                        entry.getValue()
                ))
                .collect(Collectors.toList());
        entity.setEarnedAchievements(earnedAchievements);
        return entity;
    }

    public void mergeAchievementsIntoEntity(PlayerJpaEntity existingEntity, Player player, Map<Achievement, LocalDateTime> achievements) {
        // Update basic fields from domain player
        existingEntity.setName(player.getName());
        existingEntity.setSurname(player.getSurname());
        existingEntity.setUsername(player.getUsername());
        existingEntity.setFriendIds(new ArrayList<>(player.getFriends().stream()
                .map(PlayerId::value).toList()));
        existingEntity.setFavouriteGameIds(player.getFavouriteGames().stream()
                .map(GameId::uuid)
                .collect(Collectors.toList()));
        existingEntity.setPendingInvitationIds(new ArrayList<>(player.getPendingInvitations().stream()
                .map(PlayerId::value).toList()));
        existingEntity.setLobbyInvitationIds(player.getLobbyInvitations());

        // Update stats
        List<PlayerStatsJpaEntity> statsEntities = player.getStats() == null ? List.of() :
                player.getStats().stream()
                        .map(this::toJpaStats)
                        .toList();
        existingEntity.getStats().clear();
        existingEntity.getStats().addAll(statsEntities);

        // Get IDs of already earned achievements to avoid duplicates
        java.util.Set<UUID> existingAchievementIds = existingEntity.getEarnedAchievements().stream()
                .map(ea -> ea.getAchievement().getId())
                .collect(Collectors.toSet());

        // Create entities only for new achievements
        List<EarnedAchievementJpaEntity> newEarnedAchievements = achievements.entrySet().stream()
                .filter(entry -> !existingAchievementIds.contains(entry.getKey().id().uuid()))
                .map(entry -> new EarnedAchievementJpaEntity(
                        UUID.randomUUID(),
                        existingEntity,
                        new AchievementJpaEntity(
                                entry.getKey().id().uuid(),
                                entry.getKey().gameId().uuid(),
                                entry.getKey().name(),
                                entry.getKey().description()
                        ),
                        entry.getValue()
                ))
                .toList();

        // Add only new achievements to the existing collection
        existingEntity.getEarnedAchievements().addAll(newEarnedAchievements);
    }

    private PlayerStats toDomainStats(PlayerStatsJpaEntity e) {
        return PlayerStats.create(
                StatsId.of(e.getId()),
                PlayerId.of(e.getPlayerId()),
                e.getMatchType(),
                e.getGamesPlayed(),
                e.getWins(),
                e.getLosses(),
                e.getDraws()
        );
    }

    private PlayerStatsJpaEntity toJpaStats(PlayerStats s) {
        return new PlayerStatsJpaEntity(
                s.id().id(),
                s.getPlayerId().value(),
                s.getMatchType(),
                s.gamesPlayed(),
                s.wins(),
                s.losses(),
                s.draws()
        );
    }
}