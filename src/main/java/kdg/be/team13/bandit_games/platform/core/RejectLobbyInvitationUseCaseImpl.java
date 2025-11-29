package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.RejectLobbyInvitationCommand;
import kdg.be.team13.bandit_games.platform.port.in.commands.RejectLobbyInvitationUseCase;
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
public class RejectLobbyInvitationUseCaseImpl implements RejectLobbyInvitationUseCase {
    private static final Logger log = LoggerFactory.getLogger(RejectLobbyInvitationUseCaseImpl.class);

    private final LoadLobbyPort loadLobbyPort;
    private final LoadPlayerPort loadPlayerPort;
    private final List<SavePlayerPort> savePlayerPorts;
    private final List<SaveLobbyPort> saveLobbyPorts;

    public RejectLobbyInvitationUseCaseImpl(LoadLobbyPort loadLobbyPort, LoadPlayerPort loadPlayerPort, List<SavePlayerPort> savePlayerPorts, List<SaveLobbyPort> saveLobbyPorts) {
        this.loadLobbyPort = loadLobbyPort;
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPorts = savePlayerPorts;
        this.saveLobbyPorts = saveLobbyPorts;
    }

    @Override
    public void rejectInvitation(RejectLobbyInvitationCommand command) {
        log.info("Player {} rejecting invitation to lobby {}",
                command.playerId(), command.lobbyId());

        Lobby lobby = loadLobbyPort.load(command.lobbyId())
                .orElseThrow(() -> new IllegalArgumentException("Lobby not found"));

        Player player = loadPlayerPort.loadPlayer(command.playerId())
                .orElseThrow(() -> new IllegalArgumentException("Player not found"));

        if (!player.hasLobbyInvitation(command.lobbyId())) {
            throw new IllegalStateException("Player does not have invitation to this lobby");
        }

        player.rejectLobbyInvitation(command.lobbyId());
        lobby.removeInvitation(new PlayerId(command.playerId()));


        savePlayerPorts.forEach(port -> port.save(player));
        saveLobbyPorts.forEach(port -> port.save(lobby));

        log.info("Player {} rejected invitation to lobby {}",
                command.playerId(), command.lobbyId());
    }
}
