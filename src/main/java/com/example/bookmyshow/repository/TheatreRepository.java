package com.example.bookmyshow.repository;

import com.example.bookmyshow.model.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TheatreRepository extends JpaRepository<Theatre, Long> {}
