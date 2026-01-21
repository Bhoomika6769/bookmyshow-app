package com.example.bookmyshow.controller;

import com.example.bookmyshow.model.Movie;
import com.example.bookmyshow.repository.ShowRepository;
import com.example.bookmyshow.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService service;
    private final ShowRepository showRepository;
    public MovieController(MovieService service, ShowRepository showRepository)
    {
        this.service = service;
        this.showRepository = showRepository;
    }

    @GetMapping
    public List<Movie> getMovies() {
        return service.getAllMovies();
    }

    @PostMapping
    public Movie addMovies(Movie movie) {
        return service.addMovie(movie);
    }

    @GetMapping("/browse")
    public List<Movie> browseMovies(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String language,
            @RequestParam(required = false) String genre) {

        // Start with all movies
        List<Movie> movies = service.findAll();

        // Filter by language & genre
        if (language != null) {
            movies = movies.stream()
                    .filter(m -> m.getLanguage().equalsIgnoreCase(language))
                    .collect(Collectors.toList());
        }

        if (genre != null) {
            movies = movies.stream()
                    .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                    .collect(Collectors.toList());
        }

        // Filter by city → check shows and theatres
        if (city != null) {
            movies = movies.stream()
                    .filter(m -> showRepository.existsByMovieAndTheatreCity(m, city))
                    .collect(Collectors.toList());
        }

        return movies;
    }
}

