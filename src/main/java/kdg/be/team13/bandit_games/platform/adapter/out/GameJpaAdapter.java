package kdg.be.team13.bandit_games.platform.adapter.out;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.GameJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.mappers.GameMapper;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.GameJpaRepository;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import kdg.be.team13.bandit_games.platform.port.out.SaveGamePort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class GameJpaAdapter implements SaveGamePort,
        LoadGamePort {

    private final GameJpaRepository repository;
    private final GameMapper mapper;

    public GameJpaAdapter(GameJpaRepository repository, GameMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public void save(Game game) {
        GameJpaEntity entity = mapper.toJpa(game);
        repository.save(entity);
    }

    @Override
    public Optional<Game> loadById(GameId id) {
        return repository.findById(id.uuid())
                .map(mapper::toDomain);
    }

    @Override
    public List<Game> loadAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Game> loadEndedGameById(GameId gameId) {
        return repository.findById(gameId.uuid()).map(mapper::toDomain);
    }

    @Override
    public Optional<Game> loadGameByAchievementNameAndDescription(String achievementName, String achievementDescription) {
        return repository.findGameByAchievementNameAndDescription(achievementName, achievementDescription)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Game> loadByIdAnyStatus(GameId gameId) {
        return LoadGamePort.super.loadByIdAnyStatus(gameId);
    }

    @Override
    public List<Game> loadGamesWithAchievementsForPlayer(UUID playerId) {
        return repository.findGamesWithAchievementsByPlayerId(playerId).stream()
                .map(mapper::toDomain)
                .toList();
    }
}