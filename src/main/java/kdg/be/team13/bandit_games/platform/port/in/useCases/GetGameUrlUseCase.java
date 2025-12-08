package kdg.be.team13.bandit_games.platform.port.in.useCases;

import java.util.UUID;

public interface GetGameUrlUseCase {
    String getGameUrl(UUID gameId);
}
