package com.example.bookmyshow.service;

import com.example.bookmyshow.model.Movie;
import com.example.bookmyshow.model.Show;
import com.example.bookmyshow.model.Theatre;
import com.example.bookmyshow.repository.MovieRepository;
import com.example.bookmyshow.repository.ShowRepository;
import com.example.bookmyshow.repository.TheatreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShowService {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private TheatreRepository theatreRepository;

    public Show addShow(Long movieId, Long theatreId, String showTime, int totalSeats) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new RuntimeException("Movie not found"));
        Theatre theatre = theatreRepository.findById(theatreId).orElseThrow(() -> new RuntimeException("Theatre not found"));

        Show show = new Show();
        show.setMovie(movie);
        show.setTheatre(theatre);
        show.setShowTime(showTime);
        show.setAvailableSeats(totalSeats);

        return showRepository.save(show);
    }
}

