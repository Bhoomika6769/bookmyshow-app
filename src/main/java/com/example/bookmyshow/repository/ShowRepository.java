package com.example.bookmyshow.repository;

import com.example.bookmyshow.model.Movie;
import com.example.bookmyshow.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {

    @Query("SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END FROM Show s WHERE s.movie = :movie AND s.theatre.location = :location")
    boolean existsByMovieAndTheatreCity(@Param("movie") Movie movie, @Param("location") String location);

}
