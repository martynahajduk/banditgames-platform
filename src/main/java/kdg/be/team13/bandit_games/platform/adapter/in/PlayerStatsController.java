package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.responses.PlayerStatsResponse;
import kdg.be.team13.bandit_games.platform.domain.PlayerStats;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetPlayerStatsQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetPlayerStatsUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/stats")
public class PlayerStatsController {

    private final GetPlayerStatsUseCase getPlayerStatsUseCase;

    public PlayerStatsController(final GetPlayerStatsUseCase getPlayerStatsUseCase) {
        this.getPlayerStatsUseCase = getPlayerStatsUseCase;
    }

    @GetMapping
    public ResponseEntity<List<PlayerStatsResponse>> getPlayerStats(@AuthenticationPrincipal Jwt jwt) {
        final GetPlayerStatsQuery query = new GetPlayerStatsQuery(jwt.getSubject());

        final List<PlayerStats> stats = getPlayerStatsUseCase.getPlayerStats(query);

        return ResponseEntity.ok(
                stats.stream()
                        .map(PlayerStatsResponse::from
                        ).toList());
    }
}
