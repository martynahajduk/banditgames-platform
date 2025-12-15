package kdg.be.team13.bandit_games.platform.core;


import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.platform.domain.*;
import kdg.be.team13.bandit_games.platform.exceptions.PlayerNotFoundException;
import kdg.be.team13.bandit_games.platform.port.in.commands.AcquireAchievementCommand;
import kdg.be.team13.bandit_games.platform.port.in.useCases.AcquireAchievementUseCase;
import kdg.be.team13.bandit_games.platform.port.out.LoadGamePort;
import kdg.be.team13.bandit_games.platform.port.out.LoadPlayerPort;
import kdg.be.team13.bandit_games.platform.port.out.SavePlayerPort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Transactional
public class AcquireAchievementUseCaseImpl implements AcquireAchievementUseCase {

    private final LoadPlayerPort loadPlayerPort;
    private final SavePlayerPort savePlayerPort;
    private final LoadGamePort loadGamePort;

    public AcquireAchievementUseCaseImpl(final LoadPlayerPort loadPlayerPort, final SavePlayerPort savePlayerPort, final LoadGamePort loadGamePort) {
        this.loadPlayerPort = loadPlayerPort;
        this.savePlayerPort = savePlayerPort;
        this.loadGamePort = loadGamePort;
    }

    @Override
    public void acquireAchievement(AcquireAchievementCommand command) {

        Player player = loadPlayerPort.loadPlayer(command.playerId())
                .orElseThrow(() -> new PlayerNotFoundException("Player with id: " + command.playerId() + "not found!"));

        Game game = loadGamePort.loadGameByAchievementNameAndDescription(command.name(), command.description())
                .orElseThrow(() -> new IllegalArgumentException("Game not found with achievement: " + command.name()));

        Achievement achievement = game.getAchievement(command.name());

        player.acquireAchievement(achievement.id(), command.timestamp());

        List<Game> allGames = loadGamePort.loadAll();

        Map<UUID, Achievement> achievementLookup = allGames.stream()
                .flatMap(g -> g.achievements().stream())
                .collect(java.util.stream.Collectors.toMap(a -> a.id().uuid(), a -> a));

        Map<Achievement, LocalDateTime> achievements = player.getAchievements().entrySet().stream()
                .map(entry -> {
                    Achievement ach = achievementLookup.get(entry.getKey().uuid());
                    return ach != null ? Map.entry(ach, entry.getValue()) : null;
                })
                .filter(java.util.Objects::nonNull)
                .collect(java.util.stream.Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));

        savePlayerPort.saveWithAchievements(player, achievements);
    }
}