package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.domain.Game;

import java.util.UUID;

public interface GetGameUseCase{
    Game get(UUID id);
}
