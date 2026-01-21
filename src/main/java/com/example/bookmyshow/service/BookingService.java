package com.example.bookmyshow.service;

import com.example.bookmyshow.model.Booking;
import com.example.bookmyshow.model.Movie;
import com.example.bookmyshow.model.Show;
import com.example.bookmyshow.repository.BookingRepository;
import com.example.bookmyshow.repository.MovieRepository;
import com.example.bookmyshow.repository.ShowRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ShowRepository showRepository;

    public BookingService(BookingRepository bookingRepository, ShowRepository showRepository) {
        this.bookingRepository = bookingRepository;
        this.showRepository = showRepository;
    }

    public Booking bookTickets(Long showId, int seats) {

        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        if (show.getAvailableSeats() < seats) {
            throw new RuntimeException("Not enough seats available");
        }

        show.setAvailableSeats(show.getAvailableSeats() - seats);
        showRepository.save(show);

        Booking booking = new Booking();
        booking.setShow(show);
        booking.setSeatsBooked(seats);

        return bookingRepository.save(booking);
    }


}

