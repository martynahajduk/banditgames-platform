package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.GameSession;
import kdg.be.team13.bandit_games.platform.exceptions.GameSessionNotFoundException;
import kdg.be.team13.bandit_games.platform.port.in.commands.UpdateGameSessionEndProjectionCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.UpdateGameSessionEndProjector;
import kdg.be.team13.bandit_games.platform.port.out.LoadGameSessionProjectionPort;
import kdg.be.team13.bandit_games.platform.port.out.SaveGameSessionProjectionPort;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UpdateGameSessionEndProjectorImpl implements UpdateGameSessionEndProjector {

    private final LoadGameSessionProjectionPort loadGameSessionProjectionPort;

    private final SaveGameSessionProjectionPort saveGameSessionProjectionPort;

    public UpdateGameSessionEndProjectorImpl(final LoadGameSessionProjectionPort loadGameSessionProjectionPort,
                                             final SaveGameSessionProjectionPort saveGameSessionProjectionPort) {
        this.loadGameSessionProjectionPort = loadGameSessionProjectionPort;
        this.saveGameSessionProjectionPort = saveGameSessionProjectionPort;
    }

    @Override
    public void project(UpdateGameSessionEndProjectionCommand command) {
        final GameSession gameSession = loadGameSessionProjectionPort.loadBy(command.gameSessionId()).orElseThrow(
                () -> new GameSessionNotFoundException("Game session with id: " + command.gameSessionId() + " not found!")
        );

        gameSession.end(command.winner(), command.isDraw(), command.eventPit(), command.totalMoves());

        saveGameSessionProjectionPort.save(gameSession);
    }
}
