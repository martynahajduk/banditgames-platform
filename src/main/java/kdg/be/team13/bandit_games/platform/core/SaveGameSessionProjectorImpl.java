package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.GameSession;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateGameSessionProjectionCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.SaveGameSessionProjector;
import kdg.be.team13.bandit_games.platform.port.out.SaveGameSessionProjectionPort;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class SaveGameSessionProjectorImpl implements SaveGameSessionProjector {

    private final SaveGameSessionProjectionPort saveGameSessionProjectionPort;

    public SaveGameSessionProjectorImpl(final SaveGameSessionProjectionPort saveGameSessionProjectionPort) {
        this.saveGameSessionProjectionPort = saveGameSessionProjectionPort;
    }

    @Override
    public void project(CreateGameSessionProjectionCommand command) {

        final GameSession gameSession = GameSession.create(
                command.gameId(), command.matchType(), command.aiDifficulty(), command.players(), command.eventPit(), null, null, false,
                null);

        saveGameSessionProjectionPort.save(gameSession);
    }
}
