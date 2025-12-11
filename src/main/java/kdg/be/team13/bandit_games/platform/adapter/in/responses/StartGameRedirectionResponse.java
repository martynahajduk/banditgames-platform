package kdg.be.team13.bandit_games.platform.adapter.in.responses;

import java.util.List;
import java.util.UUID;

public record StartGameRedirectionResponse(UUID gameSessionId,
                                           List<String> players,
                                           String gameUrl) {
}
