package ch.diethelm.backend.controller;

import ch.diethelm.backend.model.Game;
import ch.diethelm.backend.service.GameService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GameController.class)
class GameControllerTest {

    @Autowired
    protected MockMvc mockMvc;

    @MockitoBean
    protected GameService gameService;

    @Test
    void getAllGames_zweiSpieleVorhanden_liefert200UndListe() throws Exception {
        Game game1 = Game.builder().id(1L).title("The Witcher 3").releaseDate(LocalDate.of(2026, 1, 1)).build();
        Game game2 = Game.builder().id(2L).title("Elden Ring").releaseDate(LocalDate.of(2026, 1, 1)).build();
        when(gameService.getAllGames()).thenReturn(List.of(game1, game2));

        mockMvc.perform(get("/api/games"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].title").value("The Witcher 3"))
                .andExpect(jsonPath("$[1].title").value("Elden Ring"));

        verify(gameService).getAllGames();
    }

    @Test
    void searchByTitle_trefferVorhanden_liefert200UndTitel() throws Exception {
        Game game2 = Game.builder().id(2L).title("Elden Ring").releaseDate(LocalDate.of(2026, 1, 1)).build();
        when(gameService.searchByTitle("elden ring")).thenReturn(List.of(game2));

        mockMvc.perform(get("/api/games/search").param("title", "elden ring"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Elden Ring 2"));

        verify(gameService).searchByTitle("elden ring");
    }

    @Test
    void getGameById_unbekannteId_liefert404UndFehlermeldung() throws Exception {
        when(gameService.getGameById(99L))
                .thenThrow(new NoSuchElementException("Game 99 not found"));

        mockMvc.perform(get("/api/games/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Game 99 not found"));

        verify(gameService).getGameById(99L);
    }
}