package kdg.be.team13.bandit_games.common;

import java.time.LocalDateTime;
import java.util.UUID;

public record MoveMadeEvent(
        UUID eventId,
        EventCatalog catalog,
        LocalDateTime occuredAt,

        UUID gameSessionId,
        UUID playerId,
        String playedBy,

        String boardStateJson,
        String legalMovesJson,
        String chosenMoveJson,
        String gameStatus,
        LocalDateTime timestamp,

        Integer mctsIterations,
        Double explorationConstant,
        String visitCountsJson,
        String actionScoresJson,
        String policyVectorJson,
        Integer bestVisitCount,
        Double bestQValue,
        Double moveConfidence,
        Integer branchingFactor,
        Integer exploredActions,
        Integer mctsTreeSize,

        Integer rolloutCount,
        Double rolloutDepthAverage,
        Integer rolloutDepthMax,

        Long mctsSearchDurationMs,
        Long aiLatencyMs,

        String aiDifficulty,
        String outcome
) implements DomainEvent {

    public MoveMadeEvent(
            UUID gameSessionId,
            UUID playerId,
            String playedBy,
            String boardStateJson,
            String legalMovesJson,
            String chosenMoveJson,
            String gameStatus,
            LocalDateTime timestamp,

            Integer mctsIterations,
            Double explorationConstant,
            String visitCountsJson,
            String actionScoresJson,
            String policyVectorJson,
            Integer bestVisitCount,
            Double bestQValue,
            Double moveConfidence,
            Integer branchingFactor,
            Integer exploredActions,
            Integer mctsTreeSize,

            Integer rolloutCount,
            Double rolloutDepthAverage,
            Integer rolloutDepthMax,

            Long mctsSearchDurationMs,
            Long aiLatencyMs,

            String aiDifficulty,
            String outcome
    ) {
        this(
                UUID.randomUUID(),
                EventCatalog.MOVE_MADE,
                LocalDateTime.now(),

                gameSessionId,
                playerId,
                playedBy,

                boardStateJson,
                legalMovesJson,
                chosenMoveJson,
                gameStatus,
                timestamp,

                mctsIterations,
                explorationConstant,
                visitCountsJson,
                actionScoresJson,
                policyVectorJson,
                bestVisitCount,
                bestQValue,
                moveConfidence,
                branchingFactor,
                exploredActions,
                mctsTreeSize,

                rolloutCount,
                rolloutDepthAverage,
                rolloutDepthMax,

                mctsSearchDurationMs,
                aiLatencyMs,

                aiDifficulty,
                outcome
        );
    }

    @Override
    public LocalDateTime eventPit() {
        return occuredAt;
    }
}
