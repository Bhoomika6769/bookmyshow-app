package com.example.bookmyshow.controller;

import com.example.bookmyshow.model.Theatre;
import com.example.bookmyshow.repository.TheatreRepository;
import com.example.bookmyshow.service.TheatreService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/theatres")
public class TheatreController {

    private final TheatreService service;

    public TheatreController(TheatreService service) {
        this.service = service;
    }

    @GetMapping
    public List<Theatre> getTheatres() {
        return service.getAllTheatres();
    }

    @PostMapping
    public Theatre addTheatres(Theatre theatre){
        return service.addTheatre(theatre);
    }
}