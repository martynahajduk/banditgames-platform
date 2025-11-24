package kdg.be.team13.bandit_games.platform.core;

import kdg.be.team13.bandit_games.platform.domain.ExternalReference;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.PlayerOnLogicUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class PlayerOnLogicUseCaseImpl implements PlayerOnLogicUseCase {

    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;

    public PlayerOnLogicUseCaseImpl(LoadPlayerPort loadPlayerPort, SavePlayerPort savePlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
    }

    @Override
    public Result ensurePresent(String provider, String externalSubject, String usernameClaim) {
        UUID extUuid = UUID.fromString(externalSubject);
        ExternalReference external = new ExternalReference(extUuid);

        Optional<Player> existing = loadPlayerPort.findByExternal(external);
        if (existing.isPresent()) {
            Player player = existing.get();
            return new Result(player.getId().value().toString(), player.getUsername(),  false);
        }

        PlayerId newId = new PlayerId(extUuid);
        Player newPlayer = Player.rehydrate(newId, usernameClaim, external);
        savePlayerPort.save(newPlayer);

        return new Result(newId.value().toString(), usernameClaim, true);
    }
}