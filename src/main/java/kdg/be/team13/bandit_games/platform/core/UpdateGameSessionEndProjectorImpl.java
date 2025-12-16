package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.GameSession;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.exceptions.GameSessionNotFoundException;
import kdg.be.team13.bandit_games.platform.exceptions.PlayerNotFoundException;
import kdg.be.team13.bandit_games.platform.port.in.commands.UpdateGameSessionEndProjectionCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.UpdateGameSessionEndProjector;
import kdg.be.team13.bandit_games.platform.port.out.LoadGameSessionProjectionPort;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SaveGameSessionProjectionPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Transactional
public class UpdateGameSessionEndProjectorImpl implements UpdateGameSessionEndProjector {

    private final LoadGameSessionProjectionPort loadGameSessionProjectionPort;
    private final SaveGameSessionProjectionPort saveGameSessionProjectionPort;
    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;

    public UpdateGameSessionEndProjectorImpl(
            LoadGameSessionProjectionPort loadGameSessionProjectionPort,
            SaveGameSessionProjectionPort saveGameSessionProjectionPort,
            LoadPlayerPort loadPlayerPort,
            SavePlayerPort savePlayerPort
    ) {
        this.loadPlayerPort = loadPlayerPort;
        this.loadGameSessionProjectionPort = loadGameSessionProjectionPort;
        this.saveGameSessionProjectionPort = saveGameSessionProjectionPort;
        this.savePlayerPort = savePlayerPort;
    }

    @Override
    public void project(UpdateGameSessionEndProjectionCommand command) {

        GameSession session = loadGameSessionProjectionPort.loadBy(command.gameSessionId())
                .orElseThrow(() -> new GameSessionNotFoundException(
                        "Game session with id: " + command.gameSessionId() + " not found!"
                ));

        session.end(
                command.winner(),
                command.isDraw(),
                command.eventPit(),
                command.totalMoves()
        );

        session.getPlayers()
                .stream()
                .filter(playerId -> !"AI".equals(playerId))
                .forEach(playerId -> {
                    Player player = loadPlayerPort.loadPlayer(UUID.fromString(playerId))
                            .orElseThrow(() -> new PlayerNotFoundException(
                                    "Player with id: " + playerId + " not found!"
                            ));

                    player.updateStats(session, command.winner(), command.isDraw());
                    savePlayerPort.save(player);
                });

        saveGameSessionProjectionPort.save(session);
    }
}
