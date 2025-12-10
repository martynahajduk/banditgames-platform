package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.GameSession;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetGameSessionQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetGameSessionUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGameSessionProjectionPort;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class GetGameSessionUseCaseImpl implements GetGameSessionUseCase {

    private final LoadGameSessionProjectionPort port;

    public GetGameSessionUseCaseImpl(final LoadGameSessionProjectionPort port) {
        this.port = port;
    }

    @Override
    public GameSession getBy(GetGameSessionQuery query) {
        return port.loadBy(query.gameSessionId()).orElse(null);
    }
}
