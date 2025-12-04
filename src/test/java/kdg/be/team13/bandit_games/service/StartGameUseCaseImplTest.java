package kdg.be.team13.bandit_games.service;

import kdg.be.team13.bandit_games.game.controller.GameStartedEventListener;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.*;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.*;
import kdg.be.team13.bandit_games.platform.core.StartGameUseCaseImpl;
import kdg.be.team13.bandit_games.platform.domain.AiDifficulty;
import kdg.be.team13.bandit_games.platform.domain.MatchType;
import kdg.be.team13.bandit_games.platform.port.in.commands.StartGameCommand;
import org.instancio.Instancio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.utility.TestcontainersConfiguration;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.instancio.Select.field;

@SpringBootTest
@MockBean(GameStartedEventListener.class)  // DISABLES GameService NPE
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
@Transactional
class StartGameUseCaseImplTest {

    @Autowired private StartGameUseCaseImpl startGameUseCase;
    @Autowired private LobbyRepository lobbyRepository;
    @Autowired private PlayerJpaRepository playerJpaRepository;
    @Autowired private GameJpaRepository gameJpaRepository;

    private UUID lobbyId, hostId, gameId, playerId;

    @BeforeEach
    void setUp() {
        lobbyId = UUID.randomUUID();
        hostId = UUID.randomUUID();
        gameId = UUID.randomUUID();
        playerId = UUID.randomUUID();

        GameJpaEntity game = Instancio.of(GameJpaEntity.class)
                .set(field(GameJpaEntity::getId), gameId)
                .set(field(GameJpaEntity::getName), "TicTacToe")
                .set(field(GameJpaEntity::getDescription), "Classic TicTacToe")
                .set(field(GameJpaEntity::getAchievements), new ArrayList<>())
                .create();
        gameJpaRepository.saveAndFlush(game);

        PlayerJpaEntity host = Instancio.of(PlayerJpaEntity.class)
                .set(field(PlayerJpaEntity::getId), hostId)
                .set(field(PlayerJpaEntity::getName), "Jon")
                .set(field(PlayerJpaEntity::getSurname), "Snow")
                .set(field(PlayerJpaEntity::getUsername), "johnsnow")
                .set(field(PlayerJpaEntity::getEarnedAchievements), new ArrayList<>())
                .create();
        playerJpaRepository.saveAndFlush(host);

        LobbyJpaEntity lobby = Instancio.of(LobbyJpaEntity.class)
                .set(field(LobbyJpaEntity::getId), lobbyId)
                .set(field(LobbyJpaEntity::getHostId), hostId)
                .set(field(LobbyJpaEntity::getGameId), gameId)
                .set(field(LobbyJpaEntity::getPlayers), List.of(hostId, playerId))
                .set(field(LobbyJpaEntity::getInvitedPlayers), List.of())
                .set(field(LobbyJpaEntity::getStatus), "READY")
                .create();
        lobbyRepository.saveAndFlush(lobby);

        PlayerJpaEntity player = Instancio.of(PlayerJpaEntity.class)
                .set(field(PlayerJpaEntity::getId), playerId)
                .set(field(PlayerJpaEntity::getName), "Rick")
                .set(field(PlayerJpaEntity::getSurname), "Grimes")
                .set(field(PlayerJpaEntity::getUsername), "rickgrimes")
                .set(field(PlayerJpaEntity::getEarnedAchievements), new ArrayList<>())
                .create();
        playerJpaRepository.saveAndFlush(player);
    }

    @Test
    void startGame_pvp_succeeds() {
        StartGameCommand command = new StartGameCommand(lobbyId, MatchType.HUMAN_VS_HUMAN, null);

        startGameUseCase.startGame(command);

        LobbyJpaEntity updatedLobby = lobbyRepository.findById(lobbyId).orElseThrow();
        assertThat(updatedLobby.getStatus()).isEqualTo("STARTED");
    }

    @Test
    void startGame_pvAI_succeeds() {
        StartGameCommand command = new StartGameCommand(lobbyId, MatchType.HUMAN_VS_AI, AiDifficulty.EASY);

        startGameUseCase.startGame(command);

        LobbyJpaEntity updatedLobby = lobbyRepository.findById(lobbyId).orElseThrow();
        assertThat(updatedLobby.getStatus()).isEqualTo("STARTED");
    }

    @Test
    void startGame_persists_lobbyChanges() {
        StartGameCommand command = new StartGameCommand(lobbyId, MatchType.HUMAN_VS_HUMAN, null);

        startGameUseCase.startGame(command);

        LobbyJpaEntity reloadedLobby = lobbyRepository.findById(lobbyId).orElseThrow();
        assertThat(reloadedLobby.getStatus()).isEqualTo("STARTED");
        assertThat(reloadedLobby.getPlayers()).hasSize(2);
    }
}
