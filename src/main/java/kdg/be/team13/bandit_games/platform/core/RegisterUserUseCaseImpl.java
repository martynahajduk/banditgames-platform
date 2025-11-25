package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.RegisterUserCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.RegisterUserUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RegisterUserUseCaseImpl implements RegisterUserUseCase {

    private final SavePlayerPort savePlayerPort;
    private final LoadPlayerPort loadPlayerPort;

    public RegisterUserUseCaseImpl(final SavePlayerPort savePlayerPort, final LoadPlayerPort loadPlayerPort) {
        this.savePlayerPort = savePlayerPort;
        this.loadPlayerPort = loadPlayerPort;
    }

    @Override
    public void register(RegisterUserCommand command) {
        // Check if player already exists
        if (loadPlayerPort.loadPlayer(command.id()).isPresent()) {
            // Player already registered, do nothing
            return;
        }

        // Only create new player if they don't exist
        Player player = new Player(
                PlayerId.of(command.id()),
                command.username(),
                command.name(),
                command.surname()
        );

        savePlayerPort.save(player);
    }
}