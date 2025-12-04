//package kdg.be.team13.bandit_games.service;
//
//import kdg.be.team13.bandit_games.platform.adapter.out.entities.LobbyJpaEntity;
//import kdg.be.team13.bandit_games.platform.adapter.out.entities.GameJpaEntity;
//import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
//import kdg.be.team13.bandit_games.platform.adapter.out.repositories.LobbyRepository;
//import kdg.be.team13.bandit_games.platform.adapter.out.repositories.GameJpaRepository;
//import kdg.be.team13.bandit_games.platform.adapter.out.repositories.PlayerJpaRepository;
//import kdg.be.team13.bandit_games.platform.domain.LobbyId;
//import kdg.be.team13.bandit_games.platform.port.in.commands.CreateLobbyCommand;
//import kdg.be.team13.bandit_games.platform.port.in.useCases.CreateLobbyUseCase;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.annotation.Import;
//import org.springframework.transaction.annotation.Transactional;
//import org.testcontainers.utility.TestcontainersConfiguration;
//
//import java.util.ArrayList;
//import java.util.UUID;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//@SpringBootTest
//@Import(TestcontainersConfiguration.class)
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
//@Transactional
//class CreateLobbyTest {
//
//    @Autowired
//    private CreateLobbyUseCase createLobbyUseCase;
//
//    @Autowired
//    private PlayerJpaRepository playerJpaRepository;
//
//    @Autowired
//    private GameJpaRepository gameJpaRepository;
//
//    @Autowired
//    private LobbyRepository lobbyRepository;
//
//    private UUID hostId;
//    private UUID gameId;
//
//    @BeforeEach
//    void setUp() {
//        hostId = UUID.fromString("00000000-0000-0000-0000-000000000010");
//        gameId = UUID.fromString("00000000-0000-0000-0000-000000000020");
//
//        PlayerJpaEntity host = new PlayerJpaEntity(
//                hostId,
//                "host",
//                "Host",
//                "host@test.com"
//        );
//
//        GameJpaEntity game = new GameJpaEntity(
//                gameId,
//                "TicTacToe",
//                "Simple test game",
//                null,
//                new ArrayList<>()
//        );
//
//        playerJpaRepository.save(host);
//        gameJpaRepository.save(game);
//    }
//
//    @Test
//    void shouldCreateLobbyWithHostAndGame() {
//        CreateLobbyCommand command = new CreateLobbyCommand(
//                hostId,
//                gameId
//        );
//
//        LobbyId lobbyId = createLobbyUseCase.createLobby(command).id();
//
//        LobbyJpaEntity persisted = lobbyRepository.findById(lobbyId.uuid()).orElseThrow();
//
//        assertThat(persisted.getHostId()).isEqualTo(hostId);
//        assertThat(persisted.getGameId()).isEqualTo(gameId);
//        assertThat(persisted.getPlayers()).contains(hostId);
//    }
//}
