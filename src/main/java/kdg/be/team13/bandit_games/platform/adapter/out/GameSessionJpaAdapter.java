package kdg.be.team13.bandit_games.platform.adapter.out;

import kdg.be.team13.bandit_games.platform.adapter.out.mappers.GameSessionMapper;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.GameSessionJpaRepository;
import kdg.be.team13.bandit_games.platform.domain.GameSession;
import kdg.be.team13.bandit_games.platform.port.out.LoadGameSessionProjectionPort;
import kdg.be.team13.bandit_games.platform.port.out.SaveGameSessionProjectionPort;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class GameSessionJpaAdapter implements SaveGameSessionProjectionPort, LoadGameSessionProjectionPort {

    private final GameSessionJpaRepository repository;

    private final GameSessionMapper mapper;

    public GameSessionJpaAdapter(final GameSessionJpaRepository repository,
                                 final GameSessionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public void save(GameSession gameSession) {
        repository.save(mapper.toJpa(gameSession));
    }

    @Override
    public Optional<GameSession> loadBy(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }
}
