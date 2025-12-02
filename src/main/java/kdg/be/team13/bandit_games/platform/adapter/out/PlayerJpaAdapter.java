package kdg.be.team13.bandit_games.platform.adapter.out;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.AchievementJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.EarnedAchievementJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.mappers.PlayerMapper;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.EarnedAchievementJpaRepository;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.PlayerJpaRepository;
import kdg.be.team13.bandit_games.platform.domain.Achievement;
import kdg.be.team13.bandit_games.platform.domain.AchievementId;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class PlayerJpaAdapter implements LoadPlayerPort, SavePlayerPort {

    private static final Logger log = LoggerFactory.getLogger(PlayerJpaAdapter.class);
    private final PlayerJpaRepository repository;
    private final EarnedAchievementJpaRepository earnedAchievementRepository;
    private final PlayerMapper mapper;

    public PlayerJpaAdapter(PlayerJpaRepository repository, PlayerMapper mapper, EarnedAchievementJpaRepository earnedAchievementRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.earnedAchievementRepository = earnedAchievementRepository;
    }

    @Override
    public List<Player> loadPlayersByUsername(String username) {
        return repository.findByUsernameLike(username).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Player> loadPlayer(UUID playerId) {
        return repository.findById(playerId)
                .map(mapper::toDomain);
    }

    @Override
    public void save(Player player) {

        PlayerJpaEntity entity = mapper.toEntity(player);
        repository.save(entity);
    }

    @Override
    public void saveWithAchievements(Player player) {
        List<EarnedAchievementJpaEntity> earnedAchievementJpaEntities =
                player.getAchievements().stream().map( id ->
                        earnedAchievementRepository.findWithAchievementBy(id.uuid(), player.getId().value())).toList();

        repository.save(mapper.toEntity(player, earnedAchievementJpaEntities));
    }
}
