package kdg.be.team13.bandit_games.service;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.PlayerJpaRepository;
import kdg.be.team13.bandit_games.platform.core.SearchPlayersUseCaseImpl;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.in.queries.SearchPlayersQuery;
import org.instancio.Instancio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.utility.TestcontainersConfiguration;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.instancio.Select.field;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
class SearchPlayersServiceTest {

    @Autowired
    private SearchPlayersUseCaseImpl searchPlayersUseCase;

    @Autowired
    private PlayerJpaRepository playerJpaRepository;

    @BeforeEach
    void setUp() {
        PlayerJpaEntity johnDoe = Instancio.of(PlayerJpaEntity.class)
                .set(field(PlayerJpaEntity::getId), UUID.fromString("00000000-0000-0000-0000-000000000001"))
                .set(field(PlayerJpaEntity::getUsername), "johny_deep")
                .set(field(PlayerJpaEntity::getName), "Johny")
                .set(field(PlayerJpaEntity::getSurname), "Deep")
                .set(field(PlayerJpaEntity::getEarnedAchievements), new ArrayList<>())
                .set(field(PlayerJpaEntity::getStats), new ArrayList<>())
                .create();


        playerJpaRepository.saveAndFlush(johnDoe);
    }


    @Test
    void shouldReturnMatchingPlayers() {
        SearchPlayersQuery query = new SearchPlayersQuery("johny");
        List<Player> result = searchPlayersUseCase.search(query);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getUsername()).isEqualTo("johny_deep");
    }
}
