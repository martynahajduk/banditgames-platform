package kdg.be.team13.bandit_games.game.controller;

import kdg.be.team13.bandit_games.game.service.GameService;
import kdg.be.team13.bandit_games.game.service.dto.GameState;
import kdg.be.team13.bandit_games.game.service.dto.MoveDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("api/tictactoe")
public class TicTacToeController {

    private final GameService service;


    public TicTacToeController(GameService service) {
        this.service = service;
    }

    @PostMapping("/{gameId}/move")
    public ResponseEntity<GameState> playMove(
            @PathVariable UUID gameId,
            @RequestBody MoveDTO move) {
        GameState updatedState = service.makeMove(gameId, move.row(), move.col());
        return ResponseEntity.ok(updatedState);
    }
//    @PostMapping("/start")
//    public ResponseEntity<Void> startGame() {
//        service.startGame();
//        return ResponseEntity.ok().build();
//    }

}

