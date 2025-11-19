package kdg.be.team13.bandit_games.platform.adapter.in.responses;

import kdg.be.team13.bandit_games.platform.domain.Player;

public record PendingInvitationDto(
        String senderId,
        String senderUsername,
        String senderFullName
) {
    public static PendingInvitationDto fromDomain(Player sender) {
        return new PendingInvitationDto(
                sender.getId().value().toString(),
                sender.getUsername(),
                sender.getName() + " " + sender.getSurname()
        );
    }
}