package com.example.bookmyshow.dto;

public class BookingRequest {

    private Long showId;
    private int seats;


    public Long getShowId() { return showId; }
    public int getSeats() { return seats; }

    public void setShowId(Long showId) { this.showId = showId; }
    public void setSeats(int seats) { this.seats = seats; }
}
