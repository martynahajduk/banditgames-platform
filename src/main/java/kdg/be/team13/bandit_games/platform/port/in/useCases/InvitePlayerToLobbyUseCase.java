package kdg.be.team13.bandit_games.platform.port.in.useCases;

import kdg.be.team13.bandit_games.platform.port.in.commands.InvitePlayerToLobbyCommand;

public interface InvitePlayerToLobbyUseCase {
    void invitePlayer(InvitePlayerToLobbyCommand command);
}
