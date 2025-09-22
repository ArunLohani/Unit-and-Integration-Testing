package com.testing.demo.services;

import com.testing.demo.models.Movies;
import com.testing.demo.repository.MoviesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private final MoviesRepo moviesRepo;

    @Autowired
    public MovieService(MoviesRepo moviesRepo) {
        this.moviesRepo = moviesRepo;
    }

    // CREATE operation: Save a new movie
    public Movies createMovie(Movies movie) {
        return moviesRepo.save(movie);
    }

    // READ operation: Get all movies
    public List<Movies> getAllMovies() {
        return moviesRepo.findAll();
    }

    // READ operation: Get a single movie by ID
    public Optional<Movies> getMovieById(Long id) {
        return moviesRepo.findById(id);
    }

    // READ operation: Get movies by genre using the custom method from the repository
    public List<Movies> getMoviesByGenre(String genre) {
        return moviesRepo.findByGenre(genre);
    }

    // UPDATE operation: Update an existing movie
    public Movies updateMovie(Long id, Movies updatedMovie) {
        return moviesRepo.findById(id)
                .map(existingMovie -> {
                    existingMovie.setName(updatedMovie.getName());
                    existingMovie.setGenre(updatedMovie.getGenre());
                    existingMovie.setReleaseDate(updatedMovie.getReleaseDate());
                    return moviesRepo.save(existingMovie);
                })
                .orElseThrow(() -> new RuntimeException("Movie not found with id " + id));
    }

    // DELETE operation: Delete a movie by ID
    public void deleteMovie(Long id) {
        moviesRepo.deleteById(id);
    }
}
