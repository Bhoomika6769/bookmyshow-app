package com.example.bookmyshow.controller;

import com.example.bookmyshow.model.Show;
import com.example.bookmyshow.service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/shows")
public class ShowController {

    @Autowired
    private ShowService showService;

    @PostMapping
    public Show addShow(@RequestBody ShowRequest request) {
        return showService.addShow(request.getMovieId(), request.getTheatreId(),
                request.getShowTime(), request.getTotalSeats());
    }

    // DTO for request
    public static class ShowRequest {
        private Long movieId;
        private Long theatreId;
        private String showTime;
        private int totalSeats;

        // Getters and setters
        public Long getMovieId() { return movieId; }
        public void setMovieId(Long movieId) { this.movieId = movieId; }
        public Long getTheatreId() { return theatreId; }
        public void setTheatreId(Long theatreId) { this.theatreId = theatreId; }
        public String getShowTime() { return showTime; }
        public void setShowTime(String showTime) { this.showTime = showTime; }
        public int getTotalSeats() { return totalSeats; }
        public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    }
}