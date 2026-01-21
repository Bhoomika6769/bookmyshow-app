package com.example.bookmyshow.service;

import com.example.bookmyshow.model.Theatre;
import com.example.bookmyshow.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreService {

    private final TheatreRepository repository;

    public TheatreService(TheatreRepository repository) {
        this.repository = repository;
    }

    public List<Theatre> getAllTheatres() {
        return repository.findAll();
    }

    public  Theatre addTheatre(Theatre theatre){
        return repository.save(theatre);
    }
}


