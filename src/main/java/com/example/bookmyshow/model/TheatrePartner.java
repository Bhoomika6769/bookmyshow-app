package com.example.bookmyshow.model;

import jakarta.persistence.*;

@Entity
public class TheatrePartner {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // This generates IDs automatically
    private Long id;

    private String name;
    private String location;

    public TheatrePartner() {}

    public TheatrePartner(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Long getId() { return id; }
}

