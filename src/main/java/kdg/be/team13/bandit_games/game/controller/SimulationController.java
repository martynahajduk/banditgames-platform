package kdg.be.team13.bandit_games.game.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import kdg.be.team13.bandit_games.game.service.GameService;
import kdg.be.team13.bandit_games.game.service.dto.SimulationResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/simulation")
public class SimulationController {

    private final GameService gameService;

    public SimulationController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/ai-vs-ai")
    public SimulationResult simulateAIVsAI(
            @RequestParam int iterations,
            @RequestParam(defaultValue = "MEDIUM") String difficulty
    ) throws JsonProcessingException {
        return gameService.simulateAIVsAI(iterations, difficulty);
    }
}