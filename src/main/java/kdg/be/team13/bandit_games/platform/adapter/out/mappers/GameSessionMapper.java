package kdg.be.team13.bandit_games.platform.adapter.out.mappers;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.GameSessionJpaEntity;
import kdg.be.team13.bandit_games.platform.domain.GameSession;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class GameSessionMapper {

    public GameSessionJpaEntity toJpa(GameSession gameSession) {

        List<UUID> jpaPlayers = gameSession.getPlayers().stream()
                .map(PlayerId::value)
                .toList();

        return new GameSessionJpaEntity(gameSession.id().id(), gameSession.getMatchType(), jpaPlayers, gameSession.createdAt(),
                gameSession.endedAt(),
                gameSession.getWinner() != null ? gameSession.getWinner().value() : null,
                gameSession.draw(),
                gameSession.getTotalMoves());
    }

    public GameSession toDomain(GameSessionJpaEntity entity) {
        return GameSession.create(entity.getSessionId(),
                entity.getMatchType(),
                entity.getPlayers(),
                entity.getCreatedAt(),
                entity.getEndedAt(),
                entity.getWinner(),
                entity.getDraw(),
                entity.getTotalMoves());
    }
}
