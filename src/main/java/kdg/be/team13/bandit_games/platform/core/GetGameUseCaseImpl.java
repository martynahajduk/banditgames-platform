package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetGameUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Transactional
@Service
public class GetGameUseCaseImpl implements GetGameUseCase {
    private final LoadGamePort loadGamePort;

    public GetGameUseCaseImpl(final LoadGamePort loadGamePort) {
        this.loadGamePort = loadGamePort;
    }

    @Override
    public Game get(UUID id) {
        return loadGamePort.loadById(GameId.of(id)).orElseThrow(
                () -> new IllegalArgumentException("Game with id " + id + " not found!")
        );
    }
}
