package kdg.be.team13.bandit_games.platform.adapter.out;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.mappers.PlayerMapper;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.PlayerJpaRepository;
import kdg.be.team13.bandit_games.platform.domain.ExternalReference;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class PlayerJpaAdapter implements LoadPlayerPort, SavePlayerPort {

    private static final Logger log = LoggerFactory.getLogger(PlayerJpaAdapter.class);
    private final PlayerJpaRepository repository;
    private final PlayerMapper mapper;

    public PlayerJpaAdapter(PlayerJpaRepository repository, PlayerMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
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
        log.error("==================== SAVE CALLED ====================");
        log.error("Player ID: {}", player.getId());
        log.error("Pending invitations being saved: {}", player.getPendingInvitations());
        log.error("Thread: {}", Thread.currentThread().getName());

        // Print the full stack trace
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        log.error("FULL STACK TRACE:");
        for (StackTraceElement element : stackTrace) {
            log.error("  at {}", element);
        }
        log.error("=====================================================");

        PlayerJpaEntity entity = mapper.toEntity(player);
        repository.save(entity);
    }
}
