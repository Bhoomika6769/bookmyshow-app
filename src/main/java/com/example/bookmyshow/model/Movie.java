package com.example.bookmyshow.model;

import jakarta.persistence.*;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String language;
    private String genre;
    private int duration;

    // getters & setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLanguage() { return language; }
    public String getGenre() { return genre; }
    public int getDuration() { return duration; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setLanguage(String language) { this.language = language; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setDuration(int duration) { this.duration = duration; }
}
