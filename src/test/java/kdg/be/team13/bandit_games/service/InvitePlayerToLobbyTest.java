//package kdg.be.team13.bandit_games.service;
//
//import kdg.be.team13.bandit_games.TestContainersConfiguration;
//import kdg.be.team13.bandit_games.platform.adapter.out.entities.LobbyJpaEntity;
//import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
//import kdg.be.team13.bandit_games.platform.adapter.out.repositories.LobbyRepository;
//import kdg.be.team13.bandit_games.platform.adapter.out.repositories.PlayerJpaRepository;
//import kdg.be.team13.bandit_games.platform.core.InvitePlayerToLobbyUseCaseImpl;
//import kdg.be.team13.bandit_games.platform.domain.Lobby;
//import kdg.be.team13.bandit_games.platform.domain.LobbyStatus;
//import kdg.be.team13.bandit_games.platform.port.in.commands.InvitePlayerToLobbyCommand;
//import kdg.be.team13.bandit_games.platform.port.out.LoadLobbyPort;
//import org.instancio.Instancio;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.annotation.Import;
//import org.testcontainers.junit.jupiter.Testcontainers;
//
//
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.instancio.Select.field;
//
//@SpringBootTest
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
//@Import(TestContainersConfiguration.class)
//@Testcontainers
//class InvitePlayerToLobbyTest {
//
//    @Autowired
//    private InvitePlayerToLobbyUseCaseImpl invitePlayerToLobbyUseCase;
//
//    @Autowired
//    private PlayerJpaRepository playerJpaRepository;
//
//    @Autowired
//    private LobbyRepository lobbyRepository;
//
//    private UUID hostId;
//    private UUID friendId;
//    private UUID lobbyId;
//
//    @BeforeEach
//    void setUp() {
//        hostId = UUID.randomUUID();
//        friendId = UUID.randomUUID();
//        lobbyId = UUID.randomUUID();
//
//        String hostUsername = "host-" + hostId.toString().substring(0, 8);
//        String friendUsername = "friend-" + friendId.toString().substring(0, 8);
//
//        PlayerJpaEntity host = Instancio.of(PlayerJpaEntity.class)
//                .set(field("id"), hostId)
//                .set(field("name"), "Host")
//                .set(field("surname"), "HostSurname")
//                .set(field("username"), hostUsername)
//                .set(field("friendIds"), List.of(friendId))
//                .create();
//
//        PlayerJpaEntity friend = Instancio.of(PlayerJpaEntity.class)
//                .set(field("id"), friendId)
//                .set(field("name"), "Friend")
//                .set(field("surname"), "FriendSurname")
//                .set(field("username"), friendUsername)
//                .set(field("friendIds"), List.of(hostId))
//                .create();
//
//        playerJpaRepository.saveAll(List.of(host, friend));
//
//        LobbyJpaEntity lobby = new LobbyJpaEntity(gameSessionId, UUID.randomUUID(), hostId, "WAITING");
//        lobby.setPlayers(List.of(hostId));
//        lobby.setInvitedPlayers(List.of());
//        lobbyRepository.saveAndFlush(lobby);
//
//        // Debug
//        assertThat(lobbyRepository.findById(gameSessionId)).isPresent();
//    }
//
//
//    @Test
//    void inviteFriend_persistsInvitationInLobbyAndFriend() {
//        // Debug 1: Verify JPA entity exists
//        assertThat(lobbyRepository.findById(gameSessionId)).isPresent();
//
//        InvitePlayerToLobbyCommand command = new InvitePlayerToLobbyCommand(hostId, friendId, gameSessionId);
//
//        // Debug 2: What does the domain port see?
//        Optional<Lobby> domainLobby = loadLobbyPort.findById(gameSessionId);  // Inject LoadLobbyPort
//        System.out.println("Domain port finds lobby: " + domainLobby.isPresent());
//
//        invitePlayerToLobbyUseCase.invitePlayer(command);
//
//        LobbyJpaEntity updatedLobby = lobbyRepository.findById(gameSessionId).orElseThrow();
//        assertThat(updatedLobby.getInvitedPlayers()).contains(friendId);
//    }
//
//
//
//}
