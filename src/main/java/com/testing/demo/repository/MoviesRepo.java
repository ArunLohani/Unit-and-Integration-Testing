package com.testing.demo.repository;

import com.testing.demo.models.Movies;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MoviesRepo extends JpaRepository<Movies,Long> {

List <Movies> findByGenre(String genre);

}
