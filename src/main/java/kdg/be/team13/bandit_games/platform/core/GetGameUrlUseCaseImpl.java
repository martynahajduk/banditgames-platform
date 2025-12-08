package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetGameUrlUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Transactional
public class GetGameUrlUseCaseImpl implements GetGameUrlUseCase {
    private final LoadGamePort gamePort;

    public GetGameUrlUseCaseImpl(final LoadGamePort gamePort) {
        this.gamePort = gamePort;
    }


    @Override
    public String getGameUrl(UUID gameId) {
        return gamePort.loadById(GameId.of(gameId)).orElseThrow(
                () -> new IllegalArgumentException("Game with id " + gameId + " not found")
        ).frontendUrl();
    }
}
