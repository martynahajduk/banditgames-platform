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
                event.gameId(),
                event.gameSessionId(),
                event.playerId(),
                event.playedBy(),
                event.boardStateJson(),
                event.legalMovesJson(),
                event.chosenMoveJson(),
                event.gameStatus(),
                event.timestamp(),
                event.mctsIterations(),
                event.mctsSimulationDepth(),
                event.timeBudgetMs(),
                event.explorationConstant(),
                event.visitCountsJson(),
                event.actionScoresJson(),
                event.policyVectorJson(),
                event.bestVisitCount(),
                event.bestQValue(),
                event.isTerminal(),
                event.outcome(),
                event.reward(),
                event.heuristicValue(),
                event.aiLatencyMs(),
                event.aiDifficulty()
        );

        loggingService.save(entry);
    }
}
