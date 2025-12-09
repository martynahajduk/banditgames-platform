package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.GameId;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.CreateLobbyCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.CreateLobbyUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SaveLobbyPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CreateLobbyUseCaseImpl implements CreateLobbyUseCase {
    private static final Logger log = LoggerFactory.getLogger(CreateLobbyUseCaseImpl.class);

    private final List<SaveLobbyPort> saveLobbyPort;
    private final LoadPlayerPort loadPlayerPort;
    private final LoadGamePort loadGamePort;


    public CreateLobbyUseCaseImpl(List<SaveLobbyPort> saveLobbyPort, LoadPlayerPort loadPlayerPort, LoadGamePort loadGamePort) {
        this.saveLobbyPort = saveLobbyPort;
        this.loadPlayerPort = loadPlayerPort;
        this.loadGamePort = loadGamePort;
    }

    @Override
    public Lobby createLobby(CreateLobbyCommand command) {
        log.info("Creating lobby for game {} by host {}", command.gameId(), command.hostId());

        //TODO: check ownership
//        loadPlayerPort.loadPlayer(command.hostId());
//        loadGamePort.loadById(new GameId(command.gameSessionId()));

        Lobby lobby = Lobby.create(
                new PlayerId(command.hostId()),
                new GameId(command.gameId())
        );

        saveLobbyPort.forEach(port -> port.save(lobby));
        return lobby;
    }
}
