package com.bookinghub.bookinghub.controller;

import com.bookinghub.bookinghub.entity.Servizio;
import com.bookinghub.bookinghub.repository.ServizioRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServizioController {

    private final ServizioRepository repository;

    public ServizioController(ServizioRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Servizio> getAllServizio() {
        return repository.findAll();
    }

}
