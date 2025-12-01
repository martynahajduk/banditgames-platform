package kdg.be.team13.bandit_games.platform.port.in.dto;

import java.util.List;
import java.util.UUID;

public record LobbyInvitationDto(UUID lobbyId,
                                 UUID hostId,
                                 String hostUsername,
                                 UUID gameId,
                                 String gameName,
                                 String gameDescription,
                                 List<UUID> players,
                                 List<UUID> invitedPlayers,
                                 String status
) {}
