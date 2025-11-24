package kdg.be.team13.bandit_games.platform.port.in.commands;

import org.springframework.util.Assert;

import java.util.UUID;

public record RegisterUserCommand(UUID id, String name, String surname, String username){

    public RegisterUserCommand {
        Assert.notNull(id, "id must not be null");
        Assert.notNull(name, "name must not be null");
        Assert.notNull(surname, "surname must not be null");
        Assert.notNull(username, "username must not be null");
    }
}
