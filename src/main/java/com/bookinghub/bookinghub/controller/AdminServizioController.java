package com.bookinghub.bookinghub.controller;

import com.bookinghub.bookinghub.dto.CreazioneServizioRequest;
import com.bookinghub.bookinghub.dto.DettagliServizioResponse;
import com.bookinghub.bookinghub.dto.ServizioCreatoResponse;
import com.bookinghub.bookinghub.dto.ServizioEliminatoResponse;
import com.bookinghub.bookinghub.service.ServizioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/services")
public class AdminServizioController {

    private final ServizioService servizioService;

    public AdminServizioController(ServizioService servizioService) {
        this.servizioService = servizioService;
    }

    @PostMapping
    public ServizioCreatoResponse creaServizio(@RequestBody CreazioneServizioRequest request) {
        return servizioService.creaServizio(request);
    }

    @PutMapping("/{id}")
    public ServizioCreatoResponse updateServizio(@PathVariable Long id, @RequestBody CreazioneServizioRequest request) {
        return servizioService.updateServizio(id, request);
    }

    @GetMapping("/{id}")
    public DettagliServizioResponse getServizio(@PathVariable Long id) {
        return servizioService.findById(id);
    }

    @DeleteMapping("/{id}")
    public ServizioEliminatoResponse deleteServizio(@PathVariable Long id) {
        return servizioService.deleteServizio(id);
    }
}
