package com.example.bookmyshow.model;

import jakarta.persistence.*;

@Entity
@Table(name = "screen")
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "screen_seq")
    @SequenceGenerator(name = "screen_seq", sequenceName = "screen_seq", allocationSize = 50)
    private Long id;

    private String name; // e.g., "Screen 1"
    private int totalSeats;

    @ManyToOne
    @JoinColumn(name = "theatre_id")
    private Theatre theatre;

    // Getters and setters
}


