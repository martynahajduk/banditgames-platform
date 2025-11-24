package kdg.be.team13.bandit_games.platform.adapter.out.mappers;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.LobbyJpaEntity;
import kdg.be.team13.bandit_games.platform.domain.Lobby;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import org.springframework.stereotype.Component;

@Component
public class LobbyMapper {

    public LobbyJpaEntity toJpa(Lobby lobby) {
        LobbyJpaEntity entity = new LobbyJpaEntity(
                lobby.id().uuid(),
                lobby.gameId().uuid(),
                lobby.hostId().value(),
                lobby.status().name()
        );

        entity.setPlayers(
                lobby.players().stream()
                        .map(PlayerId::value)
                        .toList()
        );

        entity.setInvitedPlayers(
                lobby.invitedPlayers().stream()
                        .map(PlayerId::value)
                        .toList()
        );


        return entity;
    }
}
