package kdg.be.team13.bandit_games.repository;

import kdg.be.team13.bandit_games.TestContainersConfiguration;
import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.PlayerJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestContainersConfiguration.class)
class PlayerJpaRepositoryTest {

    @Autowired
    private PlayerJpaRepository playerJpaRepository;

    private PlayerJpaEntity player1;
    private PlayerJpaEntity player2;
    private PlayerJpaEntity player3;

    @BeforeEach
    void setUp() {
        player1 = new PlayerJpaEntity(
                UUID.randomUUID(),
                "Khaled",
                "One",
                "khaled@example.com"
        );
        player2 = new PlayerJpaEntity(
                UUID.randomUUID(),
                "Mitko",
                "Two",
                "mitko@example.com"
        );
        player3 = new PlayerJpaEntity(
                UUID.randomUUID(),
                "Ivan",
                "Three",
                "ivan@test.com"
        );

        playerJpaRepository.saveAll(List.of(player1, player2, player3));
    }

    @Test
    void shouldFindPlayersByUsernameLike_caseInsensitive_andContaining() {
        List<PlayerJpaEntity> result = playerJpaRepository.findByUsernameLike("example");

        assertThat(result)
                .extracting(PlayerJpaEntity::getUsername)
                .containsExactlyInAnyOrder("khaled@example.com", "mitko@example.com");
    }

    @Test
    void shouldReturnEmptyListWhenNoMatch() {
        List<PlayerJpaEntity> result = playerJpaRepository.findByUsernameLike("nomatch");

        assertThat(result).isEmpty();
    }
}
