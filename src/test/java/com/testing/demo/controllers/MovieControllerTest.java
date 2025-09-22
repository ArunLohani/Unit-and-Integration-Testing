package com.testing.demo.controllers;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.testing.demo.models.Movies;
import com.testing.demo.services.MovieService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.Month;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class MovieControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MovieService movieService;

    @Autowired
    private ObjectMapper objectMapper;

    private Movies avatarMovie;
    private Movies titanicMovie;

    @BeforeEach
    void init() {
        avatarMovie = new Movies();
        avatarMovie.setId(1L);
        avatarMovie.setName("Avatar");
        avatarMovie.setGenre("Action");
        avatarMovie.setReleaseDate(LocalDate.of(1999, Month.APRIL, 22));

        titanicMovie = new Movies();
        avatarMovie.setId(2L);
        titanicMovie.setName("Titanic");
        titanicMovie.setGenre("Romance");
        titanicMovie.setReleaseDate(LocalDate.of(2004, Month.JANUARY, 10));
    }


    @Test
    void saveMovie()
 throws Exception {

        when(movieService.createMovie(any(Movies.class))).thenReturn(avatarMovie);

        this.mockMvc.perform(post("/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(avatarMovie)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is(avatarMovie.getName())))
                .andExpect(jsonPath("$.genre", is(avatarMovie.getGenre())))
                .andExpect(jsonPath("$.releaseDate", is(avatarMovie.getReleaseDate().toString())));


    }

    @Test
    void shouldFetchOneMovieById() throws Exception {

        when(movieService.getMovieById(anyLong())).thenReturn(Optional.ofNullable(avatarMovie));

        this.mockMvc.perform(get("/movies/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is(avatarMovie.getName())))
                .andExpect(jsonPath("$.genre", is(avatarMovie.getGenre())));
    }

    @Test
    void shouldDeleteMovie() throws Exception {

        doNothing().when(movieService).deleteMovie(anyLong());

        this.mockMvc.perform(delete("/movies/{id}", 1L))
                .andExpect(status().isNoContent());

    }

    @Test
    void shouldUpdateMovie() throws Exception {

        when(movieService.updateMovie( anyLong(),any(Movies.class))).thenReturn(avatarMovie);
        this.mockMvc.perform(put("/movies/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(avatarMovie)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is(avatarMovie.getName())))
                .andExpect(jsonPath("$.genre", is(avatarMovie.getGenre())));
    }
}
