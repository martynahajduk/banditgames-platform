package kdg.be.team13.bandit_games;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.testcontainers.utility.TestcontainersConfiguration;


@SpringBootTest
@Import(TestcontainersConfiguration.class)
class BanditGamesApplicationTests {

	@Test
	void contextLoads() {
	}

}
