package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.GameSession;
import kdg.be.team13.bandit_games.platform.exceptions.GameSessionNotFoundException;
import kdg.be.team13.bandit_games.platform.port.in.commands.UpdateGameSessionPlayersProjectionCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.UpdateGameSessionPlayersProjector;
import kdg.be.team13.bandit_games.platform.port.out.LoadGameSessionProjectionPort;
import kdg.be.team13.bandit_games.platform.port.out.SaveGameSessionProjectionPort;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UpdateGameSessionPlayersProjectorImpl implements UpdateGameSessionPlayersProjector {
    private final SaveGameSessionProjectionPort saveGameSessionProjectionPort;

    private final LoadGameSessionProjectionPort loadGameSessionProjectionPort;

    public UpdateGameSessionPlayersProjectorImpl(final SaveGameSessionProjectionPort saveGameSessionProjectionPort,
                                                 final LoadGameSessionProjectionPort loadGameSessionProjectionPort) {
        this.loadGameSessionProjectionPort = loadGameSessionProjectionPort;
        this.saveGameSessionProjectionPort = saveGameSessionProjectionPort;
    }

    @Override
    public void project(UpdateGameSessionPlayersProjectionCommand command) {
        final GameSession gameSession = loadGameSessionProjectionPort.loadBy(command.gameSessionId()).orElseThrow(
                () -> new GameSessionNotFoundException("Game session with id: " + command.gameSessionId() + " not found!")
        );

        gameSession.updatePlayers(command.players());

        saveGameSessionProjectionPort.save(gameSession);
    }
}
