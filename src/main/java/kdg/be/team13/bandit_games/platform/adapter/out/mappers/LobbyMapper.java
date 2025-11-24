package kdg.be.team13.bandit_games.platform.adapter.out.mappers;

import kdg.be.team13.bandit_games.platform.adapter.out.entities.LobbyJpaEntity;
import kdg.be.team13.bandit_games.platform.domain.*;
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
    public Lobby toDomain(LobbyJpaEntity entity) {

        // Convert player UUIDs → PlayerId
        var players = entity.getPlayers()
                .stream()
                .map(PlayerId::new)
                .toList();

        // Convert invited UUIDs → PlayerId
        var invitedPlayers = entity.getInvitedPlayers()
                .stream()
                .map(PlayerId::new)
                .toList();

        return new Lobby(
                LobbyStatus.valueOf(entity.getStatus()),
                new LobbyId(entity.getId()),
                new GameId(entity.getGameId()),
                new PlayerId(entity.getHostId()),
                players,
                invitedPlayers

        );
    }

}
