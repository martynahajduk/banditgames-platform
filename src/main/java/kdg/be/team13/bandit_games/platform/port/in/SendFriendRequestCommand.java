package kdg.be.team13.bandit_games.platform.port.in;

public record SendFriendRequestCommand(String senderId, String targetUsername) {
    public SendFriendRequestCommand {
        if (senderId == null || senderId.isBlank()) {
            throw new IllegalArgumentException("SenderId cannot be empty");
        }
        if (targetUsername == null || targetUsername.isBlank()) {
            throw new IllegalArgumentException("Target username cannot be empty");
        }
    }
}
