package com.bookinghub.bookinghub.controller;

import com.bookinghub.bookinghub.dto.DettagliServizioResponse;
import com.bookinghub.bookinghub.entity.Servizio;
import com.bookinghub.bookinghub.service.ServizioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServizioController {

    private final ServizioService servizioService;

    public ServizioController(ServizioService servizioService) {
        this.servizioService = servizioService;
    }

    @GetMapping
    public List<DettagliServizioResponse> getAllServizi() {
        return servizioService.getAllServizi();
    }

    @GetMapping("/{id}")
    public DettagliServizioResponse getById(@PathVariable Long id) {
        return servizioService.findById(id);
    }

}
