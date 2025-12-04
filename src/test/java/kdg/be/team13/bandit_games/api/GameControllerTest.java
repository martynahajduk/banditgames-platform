//package kdg.be.team13.bandit_games.api;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import kdg.be.team13.bandit_games.platform.adapter.in.GameController;
//import kdg.be.team13.bandit_games.platform.domain.Game;
//import kdg.be.team13.bandit_games.platform.domain.GameId;
//import kdg.be.team13.bandit_games.platform.port.in.commands.AddAchievementCommand;
//import kdg.be.team13.bandit_games.platform.port.in.commands.AddFavouriteGameCommand;
//import kdg.be.team13.bandit_games.platform.port.in.commands.RemoveFavouriteGameCommand;
//import kdg.be.team13.bandit_games.platform.adapter.in.requests.AddAchievementRequest;
//
//import kdg.be.team13.bandit_games.platform.port.in.useCases.*;
//import org.junit.jupiter.api.Test;
//import org.mockito.ArgumentCaptor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.security.oauth2.jwt.Jwt;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
//
//import java.util.List;
//import java.util.UUID;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.BDDMockito.given;
//import static org.mockito.Mockito.verify;
//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
//
//@WebMvcTest(GameController.class)
//class GameControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @MockitoBean
//    private CreateGameUseCase createGame;
//
//    @MockitoBean
//    private AddAchievementUseCase addAchievementUseCase;
//
//    @MockitoBean
//    private GetAllGamesUseCase getAllGamesUseCase;
//
//    @MockitoBean
//    private AddFavouriteGamesUseCase addFavouriteGamesUseCase;
//
//    @MockitoBean
//    private GetFavouriteGamesUseCase getFavouriteGamesUseCase;
//
//    @MockitoBean
//    private RemoveFavouriteGameUseCase removeFavouriteGameUseCase;
//
//    @Test
//    void addAchievement_shouldCallUseCaseWithCommand() throws Exception {
//        UUID gameId = UUID.randomUUID();
//
//        var body = new AddAchievementRequest(
//                "Win 5 games of TicTacToe",
//                "Play and win five matches!"
//        );
//
//        Jwt jwtToken = Jwt.withTokenValue("token")
//                .header("alg", "none")
//                .subject(UUID.randomUUID().toString())
//                .build();
//
//        mockMvc.perform(post("/api/games/{gameId}/achievements", gameId)
//                        .with(csrf())
//                        .with(jwt().jwt(jwtToken))
//                        .contentType("application/json")
//                        .content(objectMapper.writeValueAsString(body)))
//                .andExpect(status().isOk());
//
//        ArgumentCaptor<AddAchievementCommand> captor =
//                ArgumentCaptor.forClass(AddAchievementCommand.class);
//        verify(addAchievementUseCase).addAchievement(captor.capture());
//
//        AddAchievementCommand cmd = captor.getValue();
//        assertThat(cmd.gameId()).isEqualTo(gameId);
//        assertThat(cmd.name()).isEqualTo("Win 5 games of TicTacToe");
//        assertThat(cmd.description()).isEqualTo("Play and win five matches!");
//    }
//
//    @Test
//    void listFavourites_shouldUseJwtSubjectAndMapGames() throws Exception {
//        UUID playerId = UUID.randomUUID();
//        Game game = new Game(new GameId(UUID.randomUUID()), "FavGame", "fav-desc", "fav.png",List.of());
//        given(getFavouriteGamesUseCase.listFavourites(playerId)).willReturn(List.of(game));
//
//        Jwt jwtToken = Jwt.withTokenValue("token")
//                .header("alg", "none")
//                .subject(playerId.toString())
//                .build();
//
//        mockMvc.perform(get("/api/games/favourites").with(jwt().jwt(jwtToken)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$[0].id").value(game.id().uuid().toString()))
//                .andExpect(jsonPath("$[0].name").value("FavGame"));
//    }
//
//    @Test
//    void addFavourite_shouldCallUseCaseWithJwtSubjectAndPathGameId() throws Exception {
//        UUID playerId = UUID.randomUUID();
//        UUID gameId = UUID.randomUUID();
//
//        Jwt jwtToken = Jwt.withTokenValue("token")
//                .header("alg", "none")
//                .subject(playerId.toString())
//                .build();
//
//        mockMvc.perform(post("/api/games/favourites/{gameId}", gameId)
//                        .with(jwt().jwt(jwtToken)))
//                .andExpect(status().isOk());
//
//        ArgumentCaptor<AddFavouriteGameCommand> captor = ArgumentCaptor.forClass(AddFavouriteGameCommand.class);
//        verify(addFavouriteGamesUseCase).addFavourite(captor.capture());
//
//        AddFavouriteGameCommand cmd = captor.getValue();
//        assertThat(cmd.playerId()).isEqualTo(playerId);
//        assertThat(cmd.gameId()).isEqualTo(gameId);
//    }
//
//    @Test
//    void removeFavourite_shouldCallUseCaseWithJwtSubjectAndPathGameId() throws Exception {
//        UUID playerId = UUID.randomUUID();
//        UUID gameId = UUID.randomUUID();
//
//        Jwt jwtToken = Jwt.withTokenValue("token")
//                .header("alg", "none")
//                .subject(playerId.toString())
//                .build();
//
//        mockMvc.perform(delete("/api/games/favourites/{gameId}", gameId)
//                        .with(jwt().jwt(jwtToken)))
//                .andExpect(status().isOk());
//
//        ArgumentCaptor<RemoveFavouriteGameCommand> captor = ArgumentCaptor.forClass(RemoveFavouriteGameCommand.class);
//        verify(removeFavouriteGameUseCase).removeFavourite(captor.capture());
//
//        RemoveFavouriteGameCommand cmd = captor.getValue();
//        assertThat(cmd.playerId()).isEqualTo(playerId);
//        assertThat(cmd.gameId()).isEqualTo(gameId);
//    }
//}
