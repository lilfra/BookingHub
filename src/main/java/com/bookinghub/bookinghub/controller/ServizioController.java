package com.bookinghub.bookinghub.controller;

import com.bookinghub.bookinghub.dto.DettagliServizioResponse;
import com.bookinghub.bookinghub.dto.PrenotationResponse;
import com.bookinghub.bookinghub.dto.SlotPrenotazioneResponse;
import com.bookinghub.bookinghub.entity.Utente;
import com.bookinghub.bookinghub.service.ServizioService;
import com.bookinghub.bookinghub.service.SlotPrenotazioneService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/{serviceId}")
    public DettagliServizioResponse getById(@PathVariable Long serviceId) {
        return servizioService.findById(serviceId);
    }

    @GetMapping("/{serviceId}/disponibility")
    public List<SlotPrenotazioneResponse> getDisponibilita(@PathVariable Long serviceId) {
        return slotPrenotazioneService.getDisponibilitaPerServizio(serviceId);
    }

    @PostMapping("/{serviceId}/slots/{slotId}/prenotation")
    public PrenotationResponse prenotaSlot(@PathVariable Long serviceId, @PathVariable Long slotId, @AuthenticationPrincipal Utente utente) {
        // chiama il metodo per prenotare di slotPrenotazioneService
        return slotPrenotazioneService.prenotaSlot(serviceId, slotId, utente);
    }

}
