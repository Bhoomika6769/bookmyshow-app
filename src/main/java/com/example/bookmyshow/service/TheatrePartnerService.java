package com.example.bookmyshow.service;

import com.example.bookmyshow.model.Theatre;
import com.example.bookmyshow.model.TheatrePartner;
import com.example.bookmyshow.repository.TheatrePartnerRepository;
import com.example.bookmyshow.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatrePartnerService {

    private final TheatrePartnerRepository theatrePartnerRepository;


    public TheatrePartnerService(TheatrePartnerRepository theatrePartnerRepository) {
        this.theatrePartnerRepository = theatrePartnerRepository;
    }

    public TheatrePartner addTheatrePartner(TheatrePartner theatrePartner) {
        return theatrePartnerRepository.save(theatrePartner);
    }
}

