//package kdg.be.team13.bandit_games.service;
//
//import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
//import kdg.be.team13.bandit_games.platform.adapter.out.repositories.PlayerJpaRepository;
//import kdg.be.team13.bandit_games.platform.domain.Player;
//import kdg.be.team13.bandit_games.platform.port.in.commands.AcceptFriendRequestCommand;
//import kdg.be.team13.bandit_games.platform.port.in.commands.SendFriendRequestCommand;
//import kdg.be.team13.bandit_games.platform.port.in.useCases.AcceptFriendRequestUseCase;
//import kdg.be.team13.bandit_games.platform.port.in.useCases.SendFriendRequestUseCase;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.annotation.Import;
//import org.springframework.transaction.annotation.Transactional;
//import kdg.be.team13.bandit_games.TestContainersConfiguration;
//
//import java.util.List;
//import java.util.UUID;
//
//import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
//
//@SpringBootTest
//@Import(TestContainersConfiguration.class)
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
//@Transactional
//class AcceptFriendRequestTest {
//
//    @Autowired
//    private SendFriendRequestUseCase sendFriendRequestUseCase;
//
//    @Autowired
//    private AcceptFriendRequestUseCase acceptFriendRequestUseCase;
//
//    @Autowired
//    private PlayerJpaRepository playerJpaRepository;
//
//    private UUID senderId;
//    private UUID receiverId;
//
//    @BeforeEach
//    void setUp() {
//        senderId = UUID.fromString("00000000-0000-0000-0000-000000000001");
//        receiverId = UUID.fromString("00000000-0000-0000-0000-000000000002");
//
//        PlayerJpaEntity sender = new PlayerJpaEntity(
//                senderId,
//                "sender",
//                "Sender",
//                "sender@test.com"
//        );
//
//        PlayerJpaEntity receiver = new PlayerJpaEntity(
//                receiverId,
//                "receiver",
//                "Receiver",
//                "receiver@test.com"
//        );
//        playerJpaRepository.saveAllAndFlush(List.of(sender, receiver));
//
//        SendFriendRequestCommand sendCmd = new SendFriendRequestCommand(
//                senderId.toString(),
//                "receiver@test.com"
//        );
//        sendFriendRequestUseCase.sendFriendRequest(sendCmd);
//        // debug
//        playerJpaRepository.flush(); // ensure DB state is up to date
//
//    }
//
//    @Test
//    void shouldAcceptFriendRequestAndPersistBothPlayers() {
//        AcceptFriendRequestCommand cmd = new AcceptFriendRequestCommand(
//                senderId.toString(),
//                receiverId.toString()
//        );
//
//        acceptFriendRequestUseCase.acceptFriendRequest(cmd);
//
//        PlayerJpaEntity updatedSender = playerJpaRepository.findById(senderId).orElseThrow();
//        PlayerJpaEntity updatedReceiver = playerJpaRepository.findById(receiverId).orElseThrow();
//
//        // Receiver: pending removed, sender added as friend
//        assertThat(updatedReceiver.getPendingInvitationIds()).doesNotContain(senderId);
//        assertThat(updatedReceiver.getFriendIds()).contains(senderId);
//
//        // Sender: receiver added as friend
//        assertThat(updatedSender.getFriendIds()).contains(receiverId);
//    }
//}
