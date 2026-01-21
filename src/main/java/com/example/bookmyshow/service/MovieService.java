package com.example.bookmyshow.service;



import com.example.bookmyshow.model.Movie;
import com.example.bookmyshow.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }

    public List<Movie> getAllMovies() {
        return repository.findAll();
    }
    public Movie addMovie(Movie movie){
        return  repository.save(movie);
    }
    public List<Movie> findAll(){
        return  repository.findAll();
    }

}

