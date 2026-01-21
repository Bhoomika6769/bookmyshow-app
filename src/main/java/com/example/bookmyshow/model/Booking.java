package com.example.bookmyshow.model;
import jakarta.persistence.*;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Show show;

    private int seatsBooked;

    // getters & setters
    public Long getId() { return id; }
    public Show getShow() { return show; }
    public int getSeatsBooked() { return seatsBooked; }

    public void setId(Long id) { this.id = id; }
    public void setShow(Show show) { this.show = show; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }
}
