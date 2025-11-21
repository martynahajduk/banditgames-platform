package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;
import java.util.UUID;

public record MoveMadeEvent (
        UUID eventId,
        EventCatalog catalog,
        LocalDateTime occuredAt,
        UUID gameId,
        UUID gameSessionId,
        UUID playerId,
        String playedBy,
        String boardStateJson,
        String legalMovesJson,
        String chosenMoveJson,
        String gameStatus,
        LocalDateTime timestamp,
        Integer mctsIterations,
        Integer mctsSimulationDepth,
        Integer timeBudgetMs,
        Double explorationConstant,
        String visitCountsJson,
        String actionScoresJson,
        String policyVectorJson,
        Integer bestVisitCount,
        Double bestQValue,
        Boolean isTerminal,
        String outcome,
        Double reward,
        Double heuristicValue,
        Long aiLatencyMs,
        String aiDifficulty
) implements  DomainEvent{

    public MoveMadeEvent(UUID gameId, UUID gameSessionId,
                         UUID playerId, String playedBy,
                         String boardStateJson, String legalMovesJson,
                         String chosenMoveJson, String gameStatus,
                         LocalDateTime timestamp, Integer mctsIterations,
                         Integer mctsSimulationDepth, Integer timeBudgetMs,
                         Double explorationConstant, String visitCountsJson,
                         String actionScoresJson, String policyVectorJson,
                         Integer bestVisitCount, Double bestQValue,
                         Boolean isTerminal, String outcome,
                         Double reward, Double heuristicValue,
                         Long aiLatencyMs, String aiDifficulty) {

        this(
                UUID.randomUUID(),
                EventCatalog.MOVE_MADE,
                LocalDateTime.now(),
                gameId,
                gameSessionId,
                playerId,
                playedBy,
                boardStateJson,
                legalMovesJson,
                chosenMoveJson,
                gameStatus,
                timestamp,
                mctsIterations,
                mctsSimulationDepth,
                timeBudgetMs,
                explorationConstant,
                visitCountsJson,
                actionScoresJson,
                policyVectorJson,
                bestVisitCount,
                bestQValue,
                isTerminal,
                outcome,
                reward,
                heuristicValue,
                aiLatencyMs,
                aiDifficulty
        );
    }

    @Override
    public LocalDateTime eventPit() {
        return occuredAt;
    }
}
