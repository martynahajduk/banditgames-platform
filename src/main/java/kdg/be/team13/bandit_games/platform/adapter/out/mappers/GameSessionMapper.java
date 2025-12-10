package kdg.be.team13.bandit_games.platform.adapter.out.mappers;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.GameSessionJpaEntity;
import kdg.be.team13.bandit_games.platform.domain.GameSession;
import org.springframework.stereotype.Component;

@Component
public class GameSessionMapper {

    public GameSessionJpaEntity toJpa(GameSession gameSession) {



        return new GameSessionJpaEntity(gameSession.id().id(), gameSession.getMatchType(), gameSession.getAiDifficulty(), gameSession.getPlayers(), gameSession.createdAt(),
                gameSession.endedAt(),
                gameSession.getWinner() != null ? gameSession.getWinner() : null,
                gameSession.draw(),
                gameSession.getTotalMoves());
    }

    public GameSession toDomain(GameSessionJpaEntity entity) {
        return GameSession.create(entity.getSessionId(),
                entity.getMatchType(),
                entity.getAiDifficulty(),
                entity.getPlayers(),
                entity.getCreatedAt(),
                entity.getEndedAt(),
                entity.getWinner(),
                entity.getDraw(),
                entity.getTotalMoves());
    }
}
