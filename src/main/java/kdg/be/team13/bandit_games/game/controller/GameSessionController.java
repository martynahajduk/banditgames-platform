package kdg.be.team13.bandit_games.game.controller;

import kdg.be.team13.bandit_games.game.domain.GameSession;
import kdg.be.team13.bandit_games.game.dto.GameSessionDTO;
import kdg.be.team13.bandit_games.game.service.GameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/gameSession")
public class GameSessionController {

    private final GameService gameSerice;

    public GameSessionController(final GameService gameSerice) {
        this.gameSerice = gameSerice;
    }

    @GetMapping("{id}")
    public ResponseEntity<GameSessionDTO> getGameSession(@PathVariable UUID id) {
        final GameSession gameSession = gameSerice.getGameSession(id);

        return ResponseEntity.ok().body(GameSessionDTO.from(gameSession));
    }
}
