package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.GetPendingInvitationsQuery;
import kdg.be.team13.bandit_games.platform.port.in.GetPendingInvitationsUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GetPendingInvitationsUseCaseImpl implements GetPendingInvitationsUseCase {

    private final LoadPlayerPort loadPlayerPort;

    public GetPendingInvitationsUseCaseImpl(LoadPlayerPort loadPlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
    }

    @Override
    public List<Player> getPendingInvitations(GetPendingInvitationsQuery query) {
        PlayerId playerId = PlayerId.of(query.playerId());
        Player player = loadPlayerPort.loadPlayer(playerId)
                .orElseThrow(() -> new IllegalArgumentException("Player not found: " + query.playerId()));

        List<PlayerId> senderIds = player.getPendingInvitations();
        if (senderIds.isEmpty()) {
            return List.of();
        }
        List<Player> senders = new ArrayList<>();
        for (PlayerId senderId : senderIds) {
            loadPlayerPort.loadPlayer(senderId).ifPresent(senders::add);
        }
        return senders;
    }
}
