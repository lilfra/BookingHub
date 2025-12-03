package com.bookinghub.bookinghub.service;

import com.bookinghub.bookinghub.dto.DettagliServizioResponse;
import com.bookinghub.bookinghub.entity.Servizio;
import com.bookinghub.bookinghub.exception.ServizioNotFoundException;
import com.bookinghub.bookinghub.repository.ServizioRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ServizioService {

    private final ServizioRepository servizioRepository;

    public ServizioService(ServizioRepository servizioRepository) {
        this.servizioRepository = servizioRepository;
    }

    public List<DettagliServizioResponse> getAllServizi() {
        List<Servizio> allServizi = servizioRepository.findAll();
        List<DettagliServizioResponse> allServiziResponse = new ArrayList<>();

        for(Servizio s : allServizi){
            DettagliServizioResponse infoServizio = new DettagliServizioResponse();
            infoServizio.setId(s.getId());
            infoServizio.setNome(s.getNome());
            infoServizio.setDescrizione(s.getDescrizione());
            infoServizio.setLocalita(s.getLocalita());

            allServiziResponse.add(infoServizio);
        }

        return allServiziResponse;
    }

    public DettagliServizioResponse findById(Long servizioId) {
        Optional<Servizio> byId = servizioRepository.findById(servizioId);

        if (byId.isEmpty()) {
            System.out.print("Eccezione lanciata");
            throw new ServizioNotFoundException("Servizio con id:" + servizioId + " non trovato!");
        }
        Servizio servizio = byId.get();
        DettagliServizioResponse dettagliServizioResponse = new DettagliServizioResponse();

        dettagliServizioResponse.setId(servizio.getId());
        dettagliServizioResponse.setNome(servizio.getNome());
        dettagliServizioResponse.setDescrizione(servizio.getDescrizione());
        dettagliServizioResponse.setLocalita(servizio.getLocalita());

        return dettagliServizioResponse;
    }

}
