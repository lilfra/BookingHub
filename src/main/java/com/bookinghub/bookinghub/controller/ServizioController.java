package com.bookinghub.bookinghub.controller;

import com.bookinghub.bookinghub.dto.DettagliServizioResponse;
import com.bookinghub.bookinghub.dto.SlotPrenotazioneResponse;
import com.bookinghub.bookinghub.entity.Servizio;
import com.bookinghub.bookinghub.service.ServizioService;
import com.bookinghub.bookinghub.service.SlotPrenotazioneService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServizioController {

    private final ServizioService servizioService;
    private final SlotPrenotazioneService slotPrenotazioneService;

    public ServizioController(ServizioService servizioService, SlotPrenotazioneService slotPrenotazioneService) {
        this.servizioService = servizioService;
        this.slotPrenotazioneService = slotPrenotazioneService;
    }

    @GetMapping
    public List<DettagliServizioResponse> getAllServizi() {
        return servizioService.getAllServizi();
    }

    @GetMapping("/{id}")
    public DettagliServizioResponse getById(@PathVariable Long id) {
        return servizioService.findById(id);
    }

    @GetMapping("/{id}/disponibility")
    public List<SlotPrenotazioneResponse> getDisponibilita(@PathVariable Long id) {
        return slotPrenotazioneService.getDisponibilitaPerServizio(id);
    }

}
