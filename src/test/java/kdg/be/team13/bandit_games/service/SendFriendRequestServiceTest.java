package kdg.be.team13.bandit_games.service;

import kdg.be.team13.bandit_games.TestContainersConfiguration;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.PlayerJpaRepository;
import kdg.be.team13.bandit_games.platform.port.in.commands.SendFriendRequestCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.SendFriendRequestUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
@Import(TestContainersConfiguration.class)
class SendFriendRequestServiceTest {

    @Autowired
    private SendFriendRequestUseCase sendFriendRequestUseCase;

    @Autowired
    private PlayerJpaRepository playerJpaRepository;

    private UUID senderId;
    private UUID receiverId;

    @BeforeEach
    void setUp() {
        senderId = UUID.fromString("00000000-0000-0000-0000-000000000001");
        receiverId = UUID.fromString("00000000-0000-0000-0000-000000000002");

        PlayerJpaEntity sender = new PlayerJpaEntity(
                senderId,
                "sender",
                "Sender",
                "sender@test.com"
        );

        PlayerJpaEntity receiver = new PlayerJpaEntity(
                receiverId,
                "receiver",
                "Receiver",
                "receiver@test.com"
        );

        playerJpaRepository.saveAllAndFlush(List.of(sender, receiver));
    }

    @Test
    void shouldCreatePendingInvitationForReceiver() {
        SendFriendRequestCommand cmd = new SendFriendRequestCommand(
                senderId.toString(),
                "receiver"             // targetUsername
        );

        sendFriendRequestUseCase.sendFriendRequest(cmd);

        PlayerJpaEntity updatedReceiver = playerJpaRepository.findById(receiverId).orElseThrow();
        assertThat(updatedReceiver.getPendingInvitationIds()).containsExactly(senderId);
    }
}