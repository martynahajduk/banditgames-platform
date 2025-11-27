package kdg.be.team13.bandit_games.platform.core;

import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetMyLobbyInvitationsQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetMyLobbyInvitationsUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadLobbyPort;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class GetMyLobbyInvitationsUseCaseImpl implements GetMyLobbyInvitationsUseCase {

    private static final Logger log = LoggerFactory.getLogger(GetMyLobbyInvitationsUseCaseImpl.class);

    private final LoadPlayerPort loadPlayerPort;
    private final LoadLobbyPort loadLobbyPort;

    public GetMyLobbyInvitationsUseCaseImpl(LoadPlayerPort loadPlayerPort, LoadLobbyPort loadLobbyPort) {
        this.loadPlayerPort = loadPlayerPort;
        this.loadLobbyPort = loadLobbyPort;
    }

    @Override
    public List<Lobby> getMyLobbyInvitations(GetMyLobbyInvitationsQuery query) {
        log.info("Getting lobby invitations for player {}", query.playerId());

        Player player = loadPlayerPort.loadPlayer(query.playerId())
                .orElseThrow(() -> new IllegalArgumentException("Player not found"));

        List<UUID> lobbyIds = player.getLobbyInvitations();

        log.info("Player {} has {} lobby invitations: {}",
                query.playerId(), lobbyIds.size(), lobbyIds);

        List<Lobby> lobbies = lobbyIds.stream()
                .map(loadLobbyPort::load)
                .filter(java.util.Optional::isPresent)
                .map(java.util.Optional::get)
                .toList();

        log.info("Successfully retrieved {} active lobby invitations", lobbies.size());

        return lobbies;
    }
}