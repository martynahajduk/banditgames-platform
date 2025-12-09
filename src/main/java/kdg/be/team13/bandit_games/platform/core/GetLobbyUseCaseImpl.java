package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetLobbyQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetLobbyUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadLobbyPort;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class GetLobbyUseCaseImpl implements GetLobbyUseCase {

    private final LoadLobbyPort loadLobbyPort;

    public GetLobbyUseCaseImpl(final LoadLobbyPort loadLobbyPort) {
        this.loadLobbyPort = loadLobbyPort;
    }

    @Override
    public Lobby getBy(GetLobbyQuery query) {
        return loadLobbyPort.load(query.lobbyId()).orElseThrow(
                () -> new IllegalArgumentException("Lobby with id " + query.lobbyId() + " not found!")
        );
    }
}
