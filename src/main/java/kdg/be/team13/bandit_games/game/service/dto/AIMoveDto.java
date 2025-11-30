package kdg.be.team13.bandit_games.game.service.dto;

public record AIMoveDto(
        int row,
        int col,

        // AI metadata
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
        String aiDifficulty
) {

    public MoveDTO toMoveDTO() {
        return new MoveDTO(row, col);
    }
}
