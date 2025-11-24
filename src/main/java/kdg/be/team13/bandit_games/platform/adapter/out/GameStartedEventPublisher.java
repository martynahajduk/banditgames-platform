package kdg.be.team13.bandit_games.platform.adapter.out;

import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.port.out.SaveLobbyPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class GameStartedEventPublisher implements SaveLobbyPort
{
    private static final Logger log = LoggerFactory.getLogger(GameStartedEventPublisher.class);
    private final ApplicationEventPublisher applicationEventPublisher;


    public GameStartedEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public void save(Lobby lobby) {
        log.info("publishing event for lobby {}", lobby);
        lobby.getEvents().forEach(applicationEventPublisher::publishEvent);
    }
}
