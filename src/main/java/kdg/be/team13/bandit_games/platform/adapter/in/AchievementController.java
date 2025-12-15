package kdg.be.team13.bandit_games.platform.adapter.in;

import kdg.be.team13.bandit_games.platform.adapter.in.responses.AchievementResponse;
import kdg.be.team13.bandit_games.platform.domain.Achievement;
import kdg.be.team13.bandit_games.platform.domain.Game;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetEarnedAchievementsQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetEarnedAchievementsUseCase;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetGameUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AchievementController {

    private final GetEarnedAchievementsUseCase getEarnedAchievementsUseCase;

    private final GetGameUseCase getGameUseCase;

    public AchievementController(final GetEarnedAchievementsUseCase getEarnedAchievementsUseCase,
                                 final GetGameUseCase getGameUseCase) {
        this.getEarnedAchievementsUseCase = getEarnedAchievementsUseCase;
        this.getGameUseCase = getGameUseCase;
    }

    @GetMapping("/earnedAchievements")
    public ResponseEntity<List<AchievementResponse>> getEarnedAchievements(@AuthenticationPrincipal Jwt jwt) {

        final GetEarnedAchievementsQuery query = new GetEarnedAchievementsQuery(jwt.getSubject());

        final List<Achievement> achievements = getEarnedAchievementsUseCase.get(query);

        final List<Game> games = achievements.stream().map(a -> getGameUseCase
                .get(a.gameId().uuid())).distinct().toList();

        final List<AchievementResponse> achievementResponses = achievements.stream()
                .map(achievement -> {
                    String gameName = games.stream()
                            .filter(game -> game.id().equals(achievement.gameId()))
                            .findFirst()
                            .map(Game::name)
                            .orElse("Unknown");
                    return AchievementResponse.from(achievement, gameName);
                })
                .toList();

        return ResponseEntity.ok(achievementResponses);
    }

}
