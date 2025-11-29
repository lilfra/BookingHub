package com.bookinghub.bookinghub.controller;

import com.bookinghub.bookinghub.dto.RegistrazioneUtenteRequest;
import com.bookinghub.bookinghub.dto.ResponseRegistrazioneUtente;
import com.bookinghub.bookinghub.service.UtenteService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/utente")
public class UtenteController {

    private final UtenteService utenteService;

    public UtenteController(UtenteService service) {
        utenteService = service;
    }

    @PostMapping
    public ResponseRegistrazioneUtente registerUtente(@RequestBody RegistrazioneUtenteRequest request) {
        return utenteService.registraUtente(request);
    }
}
