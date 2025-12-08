package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.AcceptLobbyInvitationCommand;

public interface AcceptLobbyInvitationUseCase {
    void acceptInvitation(AcceptLobbyInvitationCommand command);
}
