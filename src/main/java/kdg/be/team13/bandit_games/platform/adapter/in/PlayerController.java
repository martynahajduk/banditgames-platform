package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.port.in.SearchPlayersCommand;
import kdg.be.team13.bandit_games.platform.port.in.SearchPlayersUseCase;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/players")
public class PlayerController {
    private final SearchPlayersUseCase searchPlayersUseCase;

    public PlayerController(SearchPlayersUseCase searchPlayersUseCase) {
        this.searchPlayersUseCase = searchPlayersUseCase;
    }

    @GetMapping("/search")
    public List<PlayerDto> searchPlayers(@RequestParam String query) {
        SearchPlayersCommand command = new SearchPlayersCommand(query);

        List<Player> players = searchPlayersUseCase.search(command);

        return players.stream()
                .map(PlayerDto::fromDomain)
                .toList();
    }
}
