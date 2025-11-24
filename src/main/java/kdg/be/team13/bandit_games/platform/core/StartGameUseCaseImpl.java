package kdg.be.team13.bandit_games.platform.core;

import kdg.be.team13.bandit_games.common.GameStartedEvent;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.LobbyId;
import kdg.be.team13.bandit_games.platform.port.in.commands.StartGameCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.StartGameUseCase;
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

    public StartGameUseCaseImpl(List<SaveLobbyPort> saveLobbyPort, LoadLobbyPort loadLobbyPort) {
        this.saveLobbyPort = saveLobbyPort;
        this.loadLobbyPort = loadLobbyPort;
    }

    @Override
    public void startGame(StartGameCommand command) {
        Lobby lobby = loadLobbyPort.load(command.lobbyId())
                .orElseThrow(() -> new IllegalArgumentException("Lobby not found"));

       lobby.startGame(command.matchType());

        saveLobbyPort.forEach(port -> port.save(lobby));


        log.info("Lobby {} started with match type {}", lobby.id().uuid(), command.matchType());

    }
}
