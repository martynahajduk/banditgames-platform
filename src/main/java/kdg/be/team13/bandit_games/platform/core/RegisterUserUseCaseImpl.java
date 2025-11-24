package kdg.be.team13.bandit_games.platform.core;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.Player;
import kdg.be.team13.bandit_games.platform.domain.PlayerId;
import kdg.be.team13.bandit_games.platform.port.in.commands.RegisterUserCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.RegisterUserUseCase;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RegisterUserUseCaseImpl implements RegisterUserUseCase {

    private final SavePlayerPort saveUserPort;

    public RegisterUserUseCaseImpl(final SavePlayerPort saveUserPort) {
        this.saveUserPort = saveUserPort;
    }

    @Override
    public void register(RegisterUserCommand command) {
        Player player = new Player(PlayerId.of(command.id()), command.username(), command.name(),
                command.surname());

        saveUserPort.save(player);
    }
}
