package com.testing.demo.services;

import com.testing.demo.models.Movies;
import com.testing.demo.repository.MoviesRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MovieServiceTest {

    @InjectMocks
    private MovieService movieService;


    @Mock
    private  MoviesRepo repo;

    private Movies avatarMovie;
    private Movies titanicMovie;


    @BeforeEach
    void init(){
         avatarMovie = new Movies();
        avatarMovie.setId(1L);
        avatarMovie.setName("Avatar");
        avatarMovie.setGenre("Fanstasy");
        avatarMovie.setReleaseDate(LocalDate.of(2000, Month.MARCH,13));
         titanicMovie = new Movies();
        titanicMovie.setId(2L);
        titanicMovie.setName("Titanic");
        titanicMovie.setGenre("Romantic");
        titanicMovie.setReleaseDate(LocalDate.of(2000, Month.MARCH,13));


    }


    @Test
    void saveTest(){


        when(repo.save(any(Movies.class))).thenReturn(avatarMovie);

        Movies newMovie = movieService.createMovie(avatarMovie);

        assertNotNull(newMovie);
        assertThat(newMovie.getName()).isEqualTo("Avatar");

    }

    @Test
    void getAllMoviesTest(){

        List<Movies> movies = new ArrayList<>(List.of(new Movies[]{avatarMovie, titanicMovie}));

        when(repo.findAll()).thenReturn(movies);

        List<Movies> getMovies = movieService.getAllMovies();

        assertNotNull(getMovies);
        assertThat(getMovies.size()).isEqualTo(2);


    }

    @Test
    void getMovieByIdTest(){

        when(repo.findById(anyLong())).thenReturn(Optional.of(avatarMovie));

        Movies movie = movieService.getMovieById(1L).get();

        assertNotNull(movie);
        assertThat(movie.getName()).isEqualTo("Avatar");



    }

    @Test
    void getMovieByIdForException() {

        when(repo.findById(2L)).thenReturn(Optional.of(avatarMovie));
        assertThrows(RuntimeException.class, () -> {
            movieService.getMovieById(avatarMovie.getId());
        });
    }

    @Test
    void updateMovie() {

        when(repo.findById(anyLong())).thenReturn(Optional.of(avatarMovie));

        when(repo.save(any(Movies.class))).thenReturn(avatarMovie);
        avatarMovie.setGenre("Fantacy");
        Movies exisitingMovie = movieService.updateMovie(avatarMovie.getId(),avatarMovie);

        assertNotNull(exisitingMovie);
        assertEquals("Fantacy", avatarMovie.getGenre());
    }

    @Test
    void deleteMovie() {

        Long movieId = 1L;
        when(repo.findById(anyLong())).thenReturn(Optional.of(avatarMovie));
        doNothing().when(repo).delete(any(Movies.class));

        movieService.deleteMovie(movieId);

        verify(repo, times(1)).delete(avatarMovie);

    }

}
