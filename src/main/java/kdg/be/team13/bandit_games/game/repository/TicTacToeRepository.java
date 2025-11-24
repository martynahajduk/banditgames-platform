package kdg.be.team13.bandit_games.game.repository;

import kdg.be.team13.bandit_games.game.domain.GameSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TicTacToeRepository extends JpaRepository<GameSession, UUID> {
}
