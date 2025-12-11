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

    private final LoadLobbyPort port;

    public GetLobbyUseCaseImpl(final LoadLobbyPort port) {
        this.port = port;
    }

    @Override
    public Lobby getLobby(GetLobbyQuery query) {
        return port.load(query.lobbyId()).orElseThrow(
                () -> new IllegalArgumentException("Lobby with id " + query.lobbyId() + " not found!")
        );
    }
}
