package kdg.be.team13.bandit_games.gameLogging.controller;

import kdg.be.team13.bandit_games.common.MoveMadeEvent;
import kdg.be.team13.bandit_games.gameLogging.domain.AIGameplayLogEntry;
import kdg.be.team13.bandit_games.gameLogging.service.LoggingService;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class LogListener {

    private final LoggingService loggingService;

    public LogListener(final LoggingService loggingService) {
        this.loggingService = loggingService;
    }

    @ApplicationModuleListener
    public void onMove(final MoveMadeEvent event) {

        AIGameplayLogEntry entry = new AIGameplayLogEntry(
                event.gameSessionId(),
                event.playerId(),
                event.playedBy(),
                event.boardStateJson(),
                event.legalMovesJson(),
                event.chosenMoveJson(),
                event.gameStatus(),
                event.timestamp(),

                event.mctsIterations(),
                event.explorationConstant(),
                event.visitCountsJson(),
                event.actionScoresJson(),
                event.policyVectorJson(),
                event.bestVisitCount(),
                event.bestQValue(),
                event.moveConfidence(),
                event.branchingFactor(),
                event.exploredActions(),
                event.mctsTreeSize(),
                event.rolloutCount(),
                event.rolloutDepthAverage(),
                event.rolloutDepthMax(),
                event.mctsSearchDurationMs(),
                event.aiLatencyMs(),

                event.aiDifficulty(),
                event.outcome()
        );

        loggingService.save(entry);
    }
}
