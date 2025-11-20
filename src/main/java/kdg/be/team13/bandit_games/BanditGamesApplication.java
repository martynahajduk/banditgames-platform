package kdg.be.team13.bandit_games;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.modulith.Modulith;

@Modulith
public class BanditGamesApplication {

	private static final Logger log = LoggerFactory.getLogger(BanditGamesApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(BanditGamesApplication.class, args);
	}


	// Display loaded modules
	@EventListener(ApplicationReadyEvent.class)
	public void onApplicationReady() {
		log.info("Loaded BanditGames modules:");
		ApplicationModules modules = ApplicationModules.of(BanditGamesApplication.class);
		modules.forEach(module -> log.info("{}", module.getBasePackage()));
	}
}
