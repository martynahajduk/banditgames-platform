package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.queries.GetPendingInvitationsQuery;
import kdg.be.team13.bandit_games.platform.port.in.useCases.GetPendingInvitationsUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class GetPendingInvitationsUseCaseImpl implements GetPendingInvitationsUseCase {

    private static final Logger log = LoggerFactory.getLogger(GetPendingInvitationsUseCaseImpl.class);
    private final LoadPlayerPort loadPlayerPort;

    public GetPendingInvitationsUseCaseImpl(LoadPlayerPort loadPlayerPort) {
        this.loadPlayerPort = loadPlayerPort;
    }

    @Override
    public List<Player> getPendingInvitations(GetPendingInvitationsQuery query) {
        Player player = loadPlayerPort.loadPlayer(query.playerId())
                .orElseThrow(() -> new IllegalArgumentException("Player not found: " + query.playerId()));

        List<PlayerId> senderIds = player.getPendingInvitations();
        log.info("pending invitations {}", senderIds);
        if (senderIds.isEmpty()) {
            return List.of();
        }
        List<Player> senders = new ArrayList<>();
        for (PlayerId senderId : senderIds) {
            loadPlayerPort.loadPlayer(senderId.value()).ifPresent(senders::add);
        }
        return senders;
    }
}
