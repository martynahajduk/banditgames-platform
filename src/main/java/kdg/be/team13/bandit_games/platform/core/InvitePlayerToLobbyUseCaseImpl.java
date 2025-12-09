package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.InvitePlayerToLobbyCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.InvitePlayerToLobbyUseCase;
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
public class InvitePlayerToLobbyUseCaseImpl implements InvitePlayerToLobbyUseCase {
    private static final Logger log = LoggerFactory.getLogger(InvitePlayerToLobbyUseCaseImpl.class);

    private final LoadLobbyPort loadLobbyPort;
    private final LoadPlayerPort loadPlayerPort;
    private final List<SaveLobbyPort> saveLobbyPorts;
    private final List<SavePlayerPort> savePlayerPorts;

    public InvitePlayerToLobbyUseCaseImpl(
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
    public void invitePlayer(InvitePlayerToLobbyCommand command) {
        log.info("Inviting player {} to lobby {} by host {}",
                command.friendId(), command.lobbyId(), command.hostId());

        Lobby lobby = loadLobbyPort.load(command.lobbyId())
                .orElseThrow(() -> new IllegalArgumentException("Lobby not found"));

        if (!lobby.hostId().value().equals(command.hostId())) {
            throw new IllegalStateException("Only the host can invite players to the lobby");
        }

        Player host = loadPlayerPort.loadPlayer(command.hostId())
                .orElseThrow(() -> new IllegalArgumentException("Host not found"));

        Player friend = loadPlayerPort.loadPlayer(command.friendId())
                .orElseThrow(() -> new IllegalArgumentException("Friend not found"));

        if (!host.isFriendsWith(String.valueOf(command.friendId()))) {
            throw new IllegalStateException("Can only invite friends to lobby");
        }

        lobby.invite(PlayerId.of(command.friendId()));

        friend.receiveLobbyInvitation(command.lobbyId());

        saveLobbyPorts.forEach(port -> port.save(lobby));
        savePlayerPorts.forEach(port -> port.save(friend));

        log.info("Player {} successfully invited to lobby {}", command.friendId(), command.lobbyId());
    }
}