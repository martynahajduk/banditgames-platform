package kdg.be.team13.bandit_games.game.controller;

import kdg.be.team13.bandit_games.common.GameStartedEvent;
import kdg.be.team13.bandit_games.game.service.GameService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class GameStartedEventListener {


    private static final Logger log = LoggerFactory.getLogger(GameStartedEventListener.class);
    private final GameService gameService;

    public GameStartedEventListener(GameService gameService) {
        this.gameService = gameService;
    }


    @EventListener
    public void onGameStartedEvent(GameStartedEvent event) {
        log.error("niga came here");
        gameService.startGame(event);
    }

}


