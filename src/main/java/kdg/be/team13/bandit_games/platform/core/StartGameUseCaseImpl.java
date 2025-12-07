package kdg.be.team13.bandit_games.platform.core;

import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.port.in.commands.StartGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.StartGameUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import kdg.be.team13.bandit_games.platform.port.out.LoadLobbyPort;
import kdg.be.team13.bandit_games.platform.port.out.SaveLobbyPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StartGameUseCaseImpl implements StartGameUseCase {

    private static final Logger log = LoggerFactory.getLogger(StartGameUseCaseImpl.class);

    private final List<SaveLobbyPort> saveLobbyPort;
    private final LoadLobbyPort loadLobbyPort;
    private final LoadGamePort loadGamePort;

    public StartGameUseCaseImpl(List<SaveLobbyPort> saveLobbyPort, LoadLobbyPort loadLobbyPort,
                                LoadGamePort loadGamePort) {
        this.saveLobbyPort = saveLobbyPort;
        this.loadLobbyPort = loadLobbyPort;
        this.loadGamePort = loadGamePort;
    }

    @Override
    public Lobby startGame(StartGameCommand command) {
        Lobby lobby = loadLobbyPort.load(command.lobbyId())
                .orElseThrow(() -> new IllegalArgumentException("Lobby not found"));

        Game game = loadGamePort.loadById(lobby.gameId()).orElseThrow(
                () -> new IllegalArgumentException("Game with id: " + lobby.gameId().uuid() + " for this lobby not found!")
        );

        lobby.startGame(command.matchType(), command.difficulty());

        saveLobbyPort.forEach(port -> port.save(lobby));

        log.info("Lobby {} started with match type {}", lobby.id().uuid(), command.matchType());

        return lobby;
    }

}
