package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.port.in.dto.LobbyInvitationDto;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetMyLobbyInvitationsQuery;

import java.util.List;

public interface GetMyLobbyInvitationsUseCase {
    List<LobbyInvitationDto> getMyLobbyInvitations(GetMyLobbyInvitationsQuery query);
}
