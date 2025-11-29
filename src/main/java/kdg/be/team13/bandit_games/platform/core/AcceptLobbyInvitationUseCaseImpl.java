package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.AcceptLobbyInvitationCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.AcceptLobbyInvitationUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadLobbyPort;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SaveLobbyPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class AcceptLobbyInvitationUseCaseImpl implements AcceptLobbyInvitationUseCase {
    private static final Logger log = LoggerFactory.getLogger(AcceptLobbyInvitationUseCaseImpl.class);

    private final LoadLobbyPort loadLobbyPort;
    private final LoadPlayerPort loadPlayerPort;
    private final List<SaveLobbyPort> saveLobbyPorts;
    private final List<SavePlayerPort> savePlayerPorts;

    public AcceptLobbyInvitationUseCaseImpl(
            LoadLobbyPort loadLobbyPort,
            LoadPlayerPort loadPlayerPort,
            List<SaveLobbyPort> saveLobbyPorts,
            List<SavePlayerPort> savePlayerPorts) {
        this.loadLobbyPort = loadLobbyPort;
        this.loadPlayerPort = loadPlayerPort;
        this.saveLobbyPorts = saveLobbyPorts;
        this.savePlayerPorts = savePlayerPorts;
    }


    @Override
    public void acceptInvitation(AcceptLobbyInvitationCommand command) {
        log.info("Player {} accepting invitation to lobby {}",
                command.playerId(), command.lobbyId());

        Lobby lobby = loadLobbyPort.load(command.lobbyId())
                .orElseThrow(() -> new IllegalArgumentException("Lobby not found"));

        Player player = loadPlayerPort.loadPlayer(command.playerId())
                .orElseThrow(() -> new IllegalArgumentException("Player not found"));

        if (!player.hasLobbyInvitation(command.lobbyId())) {
            throw new IllegalStateException("Player does not have invitation to this lobby");
        }

        lobby.join(new PlayerId(command.playerId()));

        player.acceptLobbyInvitation(command.lobbyId());

        saveLobbyPorts.forEach(port -> port.save(lobby));
        savePlayerPorts.forEach(port -> port.save(player));

        log.info("Player {} successfully joined lobby {}. Status: {}, Players count: {}",
                command.playerId(), command.lobbyId(), lobby.status(), lobby.players().size());
    }
}
