package kdg.be.team13.bandit_games.platform.port.in;

public record AcceptFriendRequestCommand(String receiverId, String senderId) {
    public AcceptFriendRequestCommand {
        if (receiverId == null || receiverId.isBlank()) {
            throw new IllegalArgumentException("ReceiverId cannot be empty");
        }
        if (senderId == null || senderId.isBlank()) {
            throw new IllegalArgumentException("SenderId cannot be empty");
        }
    }
}
