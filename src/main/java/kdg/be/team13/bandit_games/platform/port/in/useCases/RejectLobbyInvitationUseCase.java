package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.RejectLobbyInvitationCommand;

public interface RejectLobbyInvitationUseCase {
    void rejectInvitation(RejectLobbyInvitationCommand command);
}
