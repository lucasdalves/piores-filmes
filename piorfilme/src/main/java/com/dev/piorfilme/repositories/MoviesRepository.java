package com.dev.piorfilme.repositories;

import com.dev.piorfilme.entities.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MoviesRepository extends JpaRepository<Movie, Long> {

    @Query("SELECT m FROM Movie m WHERE m.producers IN (SELECT m2.producers FROM Movie m2 WHERE m2.winner = TRUE GROUP BY m2.producers  HAVING COUNT(m2) > 1) ORDER BY m.producers ASC, m.yearMovie DESC")
    List<Movie> fetch();

}
