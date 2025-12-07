package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.*;
import kdg.be.team13.bandit_games.platform.port.in.dto.LobbyInvitationDto;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetMyLobbyInvitationsQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetMyLobbyInvitationsUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import kdg.be.team13.bandit_games.platform.port.out.LoadLobbyPort;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class GetMyLobbyInvitationsUseCaseImpl implements GetMyLobbyInvitationsUseCase {

    private static final Logger log = LoggerFactory.getLogger(GetMyLobbyInvitationsUseCaseImpl.class);

    private final LoadPlayerPort loadPlayerPort;
    private final LoadLobbyPort loadLobbyPort;
    private final LoadGamePort loadGamePort;

    public GetMyLobbyInvitationsUseCaseImpl(LoadPlayerPort loadPlayerPort, LoadLobbyPort loadLobbyPort, LoadGamePort loadGamePort) {
        this.loadPlayerPort = loadPlayerPort;
        this.loadLobbyPort = loadLobbyPort;
        this.loadGamePort = loadGamePort;
    }

    @Override
    public List<LobbyInvitationDto> getMyLobbyInvitations(GetMyLobbyInvitationsQuery query) {
        log.info("Getting lobby invitations for player {}", query.playerId());

        Player player = loadPlayerPort.loadPlayer(query.playerId())
                .orElseThrow(() -> new IllegalArgumentException("Player not found"));

        List<UUID> lobbyIds = player.getLobbyInvitations();
        log.info("Player has {} lobby invitations", lobbyIds.size());

        List<LobbyInvitationDto> invitations = lobbyIds.stream()
                .map(loadLobbyPort::load)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(lobby -> {
                    Game game = loadGamePort.loadById(new GameId(lobby.gameId().uuid()))
                            .orElseThrow(() -> new IllegalArgumentException(
                                    "Game not found: " + lobby.gameId().uuid()));

                    Player host = loadPlayerPort.loadPlayer(lobby.hostId().value())
                            .orElseThrow(() -> new IllegalArgumentException(
                                    "Host not found: " + lobby.hostId().value()));

                    return new LobbyInvitationDto(
                            lobby.id().uuid(),
                            lobby.hostId().value(),
                            host.getUsername(),
                            lobby.gameId().uuid(),
                            game.name(),
                            game.frontendUrl(),
                            lobby.players().stream().map(PlayerId::value).toList(),
                            lobby.invitedPlayers().stream().map(PlayerId::value).toList(),
                            lobby.status().name()
                    );
                })
                .toList();

        log.info("Successfully retrieved {} lobby invitations", invitations.size());
        return invitations;
    }
}