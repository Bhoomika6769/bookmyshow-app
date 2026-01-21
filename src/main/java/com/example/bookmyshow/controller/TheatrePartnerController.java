package com.example.bookmyshow.controller;

import com.example.bookmyshow.model.Theatre;
import com.example.bookmyshow.model.TheatrePartner;
import com.example.bookmyshow.service.TheatrePartnerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * B2B Controller
 */
@RestController
@RequestMapping("/partners")
public class TheatrePartnerController {

    private final TheatrePartnerService service;

    public TheatrePartnerController(TheatrePartnerService service) {
        this.service = service;
    }


    @PostMapping
    public TheatrePartner onboard(@RequestBody TheatrePartner partner) {
        return service.addTheatrePartner(partner);
    }
}

