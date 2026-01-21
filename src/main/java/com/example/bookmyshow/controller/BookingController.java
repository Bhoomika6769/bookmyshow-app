package com.example.bookmyshow.controller;

import com.example.bookmyshow.dto.BookingRequest;
import com.example.bookmyshow.model.Booking;
import com.example.bookmyshow.model.Movie;
import com.example.bookmyshow.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public Booking book(@RequestBody BookingRequest request) {
        return service.bookTickets(request.getShowId(), request.getSeats());
    }


}

