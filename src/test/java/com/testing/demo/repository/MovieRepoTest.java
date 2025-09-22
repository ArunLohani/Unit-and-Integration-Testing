package com.testing.demo.repository;

import com.testing.demo.models.Movies;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
public class MovieRepoTest {

    @Autowired
    private MoviesRepo repo;

    private Movies avatarMovie;
    private Movies titanicMovie;

    @BeforeEach
    void init(){

         avatarMovie = new Movies();
        avatarMovie.setName("Avatar");
        avatarMovie.setGenre("Fictional");
        avatarMovie.setReleaseDate(LocalDate.of(2000, Month.JUNE , 14));

         titanicMovie = new Movies();
        titanicMovie.setName("Titanic");
        titanicMovie.setGenre("Romantic");
        titanicMovie.setReleaseDate(LocalDate.of(2000, Month.JUNE , 14));


    }



    @Test
    @DisplayName("Test to save a movie")
    void saveMovie(){

        //act

        Movies movie = repo.save(avatarMovie);


        //assert

        assertNotNull(movie);
        assertThat(movie.getId()).isNotEqualTo(null);
    }

    @Test
    @DisplayName("it should get all the movies")
    void getAllMovies(){

    repo.save(avatarMovie);
        repo.save(titanicMovie);


        List<Movies> movies = repo.findAll();


        assertNotNull(movies);

        assertThat(movies).isNotNull();

        assertEquals(2 , movies.size());




    }


    @Test
    @DisplayName("it should return a Movie by id")
    void getMovieById(){

        Movies movie = repo.save(avatarMovie);

        Long id = movie.getId();

        Movies foundMovie = repo.findById(id).get();

        assertNotNull(foundMovie);

        assertEquals("Fictional",foundMovie.getGenre());






    }


    @Test
    @DisplayName("Movie should be updated")
    void updateMovie(){

        Movies movie = repo.save(avatarMovie);

        movie.setGenre("Fantasy");

        Movies updatedMovie = repo.save(movie);

        assertNotNull(updatedMovie);
        assertEquals("Fantasy",updatedMovie.getGenre());

        assertEquals("Avatar", updatedMovie.getName());


    }

    @Test
    @DisplayName("It should delete the movie")
    void deleteMovie (){


       Movies savedMovie =  repo.save(avatarMovie);


        repo.deleteById(savedMovie.getId());

        List<Movies> list = repo.findAll();

        Optional<Movies> exitingMovie = repo.findById(savedMovie.getId());

        assertEquals(0, list.size());
        assertThat(exitingMovie).isEmpty();


    }

    @Test
    @DisplayName("It Should return movie with genre Romantic")

    void getMovieWithGenre(){

repo.save(avatarMovie);

        repo.save(titanicMovie);


        List<Movies> movies = repo.findByGenre("Romantic");

        assertNotNull(movies);
        assertEquals(1, movies.size());




    }

}
