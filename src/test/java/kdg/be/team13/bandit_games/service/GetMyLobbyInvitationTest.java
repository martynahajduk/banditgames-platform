package kdg.be.team13.bandit_games.service;

import kdg.be.team13.bandit_games.TestContainersConfiguration;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.GameJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.LobbyJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.GameJpaRepository;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.LobbyRepository;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.PlayerJpaRepository;
import kdg.be.team13.bandit_games.platform.core.GetMyLobbyInvitationsUseCaseImpl;
import kdg.be.team13.bandit_games.platform.port.in.dto.LobbyInvitationDto;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetMyLobbyInvitationsQuery;
import org.instancio.Instancio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.instancio.Select.field;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestContainersConfiguration.class)
@Transactional
class GetMyLobbyInvitationTest {

    @Autowired
    private GetMyLobbyInvitationsUseCaseImpl getMyLobbyInvitationsUseCase;

    @Autowired
    private PlayerJpaRepository playerJpaRepository;

    @Autowired
    private LobbyRepository lobbyRepository;

    @Autowired
    private GameJpaRepository gameJpaRepository;

    private UUID playerId;
    private UUID hostId;
    private UUID lobbyId;
    private UUID gameId;


    @BeforeEach
    void setUp() {
        playerId = UUID.randomUUID();
        hostId = UUID.randomUUID();
        lobbyId = UUID.randomUUID();
        gameId = UUID.randomUUID();

        GameJpaEntity game = Instancio.of(GameJpaEntity.class)
                .set(field(GameJpaEntity::getId), gameId)
                .set(field(GameJpaEntity::getName), "TicTacToe")
                .set(field(GameJpaEntity::getDescription), "Classic TicTacToe game")
                .set(field(GameJpaEntity::getFrontendUrl), "http://tictactoe")
                .set(field(GameJpaEntity::getImageUrl), "http://image")
                .set(field(GameJpaEntity::getAchievements), new ArrayList<>())
                .create();
        gameJpaRepository.saveAndFlush(game);

        PlayerJpaEntity host = Instancio.of(PlayerJpaEntity.class)
                .set(field(PlayerJpaEntity::getId), hostId)
                .set(field(PlayerJpaEntity::getName), "asfour")
                .set(field(PlayerJpaEntity::getSurname), "khaled")
                .set(field(PlayerJpaEntity::getUsername), "Beast")
                .set(field(PlayerJpaEntity::getEarnedAchievements), new ArrayList<>())
                .set(field(PlayerJpaEntity::getStats), new ArrayList<>())
                .create();
        playerJpaRepository.saveAndFlush(host);

        LobbyJpaEntity lobby = Instancio.of(LobbyJpaEntity.class)
                .set(field(LobbyJpaEntity::getId), lobbyId)
                .set(field(LobbyJpaEntity::getHostId), hostId)
                .set(field(LobbyJpaEntity::getGameId), gameId)
                .set(field(LobbyJpaEntity::getPlayers), List.of(hostId))
                .set(field(LobbyJpaEntity::getInvitedPlayers), List.of(playerId))
                .set(field(LobbyJpaEntity::getStatus), "WAITING")
                .create();
        lobbyRepository.saveAndFlush(lobby);

        PlayerJpaEntity player = Instancio.of(PlayerJpaEntity.class)
                .set(field(PlayerJpaEntity::getId), playerId)
                .set(field(PlayerJpaEntity::getName), "Jane")
                .set(field(PlayerJpaEntity::getSurname), "Smith")
                .set(field(PlayerJpaEntity::getUsername), "janesmith")
                .set(field(PlayerJpaEntity::getLobbyInvitationIds), List.of(lobbyId))
                .set(field(PlayerJpaEntity::getEarnedAchievements), new ArrayList<>())
                .set(field(PlayerJpaEntity::getStats), new ArrayList<>())
                .create();
        playerJpaRepository.saveAndFlush(player);
    }

    @Test
    void getMyLobbyInvitations_returnsLobbyInvitationDtos() {
        GetMyLobbyInvitationsQuery query = new GetMyLobbyInvitationsQuery(playerId);

        List<LobbyInvitationDto> invitations = getMyLobbyInvitationsUseCase.getMyLobbyInvitations(query);

        assertThat(invitations).isNotEmpty();
        LobbyInvitationDto invitation = invitations.get(0);

        assertThat(invitation.lobbyId()).isEqualTo(lobbyId);
        assertThat(invitation.hostId()).isEqualTo(hostId);
        assertThat(invitation.hostUsername()).isEqualTo("Beast");
        assertThat(invitation.gameId()).isEqualTo(gameId);
        assertThat(invitation.gameName()).isEqualTo("TicTacToe");
        assertThat(invitation.players()).containsExactly(hostId);
        assertThat(invitation.invitedPlayers()).containsExactly(playerId);
        assertThat(invitation.status()).isEqualTo("WAITING");
    }
}
