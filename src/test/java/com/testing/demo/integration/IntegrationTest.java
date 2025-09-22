package com.testing.demo.integration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import com.testing.demo.models.Movies;
import com.testing.demo.repository.MoviesRepo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.web.client.RestTemplate;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class IntegrationTest {

    @LocalServerPort
    private int port;

    private String baseUrl = "http://localhost";

    private static RestTemplate restTemplate;

    private Movies avatarMovie;
    private Movies titanicMovie;

    @Autowired
    private MoviesRepo movieRepository;

    @BeforeAll
    public static void init() {
        restTemplate = new RestTemplate();
    }

    @BeforeEach
    public void beforeSetup() {
        baseUrl = baseUrl + ":" + port + "/movies";

        avatarMovie = new Movies();
        avatarMovie.setName("Avatar");
        avatarMovie.setGenre("Action");
        avatarMovie.setReleaseDate(LocalDate.of(2000, Month.APRIL, 23));

        titanicMovie = new Movies();
        titanicMovie.setName("Titanic");
        titanicMovie.setGenre("Romance");
        titanicMovie.setReleaseDate(LocalDate.of(2004, Month.JANUARY, 10));

        avatarMovie = movieRepository.save(avatarMovie);
        titanicMovie = movieRepository.save(titanicMovie);
    }

    @AfterEach
    public void afterSetup() {
        movieRepository.deleteAll();
    }

    @Test
    void shouldCreateMovieTest() {
        Movies hangoverMovie = new Movies();
        hangoverMovie.setName("Hangover");
        hangoverMovie.setGenre("Comedy");
        hangoverMovie.setReleaseDate(LocalDate.of(2004, Month.DECEMBER, 31));

        Movies newMovie = restTemplate.postForObject(baseUrl, hangoverMovie, Movies.class);

        assertNotNull(newMovie);
        assertThat(newMovie.getId()).isNotNull();
    }

    @Test
    void shouldFetchMoviesTest() {

        List<Movies> list = restTemplate.getForObject(baseUrl, List.class);

        assertThat(list.size()).isEqualTo(2);
    }

    @Test
    void shouldFetchOneMovieByIdTest() {

        Movies existingMovie = restTemplate.getForObject(baseUrl+"/"+avatarMovie.getId(), Movies.class);

        assertNotNull(existingMovie);
        assertEquals("Avatar", existingMovie.getName());
    }

    @Test
    void shouldDeleteMovieTest() {

        restTemplate.delete(baseUrl+"/"+avatarMovie.getId());

        int count = movieRepository.findAll().size();

        assertEquals(1, count);
    }

    @Test
    void shouldUpdateMovieTest() {

        avatarMovie.setGenre("Fantacy");

        restTemplate.put(baseUrl+"/{id}", avatarMovie, avatarMovie.getId());

        Movies existingMovie = restTemplate.getForObject(baseUrl+"/"+avatarMovie.getId(), Movies.class);

        assertNotNull(existingMovie);
        assertEquals("Fantacy", existingMovie.getGenre());
    }
}














