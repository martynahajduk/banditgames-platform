package kdg.be.team13.bandit_games.platform.adapter.out;

import kdg.be.team13.bandit_games.platform.adapter.out.mappers.LobbyMapper;
import kdg.be.team13.bandit_games.platform.adapter.out.repositories.LobbyRepository;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.port.out.SaveLobbyPort;
import org.springframework.stereotype.Component;

@Component
public class LobbyJpaAdapter implements SaveLobbyPort {

    private final LobbyRepository repo;
    private final LobbyMapper mapper;

    public LobbyJpaAdapter(LobbyRepository repo, LobbyMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public void save(Lobby lobby) {
        repo.save(mapper.toJpa(lobby));
    }
}