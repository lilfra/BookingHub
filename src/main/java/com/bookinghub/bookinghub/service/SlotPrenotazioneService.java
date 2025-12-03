package com.bookinghub.bookinghub.service;

import com.bookinghub.bookinghub.dto.SlotPrenotazioneResponse;
import com.bookinghub.bookinghub.entity.Servizio;
import com.bookinghub.bookinghub.entity.SlotPrenotazione;
import com.bookinghub.bookinghub.exception.ServizioNotFoundException;
import com.bookinghub.bookinghub.repository.ServizioRepository;
import com.bookinghub.bookinghub.repository.SlotPrenotazioneRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SlotPrenotazioneService {

    private final SlotPrenotazioneRepository slotPrenotazioneRepository;
    private final ServizioRepository servizioRepository;

    public SlotPrenotazioneService(SlotPrenotazioneRepository slotPrenotazioneRepository, ServizioRepository servizioRepository) {
        this.slotPrenotazioneRepository = slotPrenotazioneRepository;
        this.servizioRepository = servizioRepository;
    }

    public List<SlotPrenotazioneResponse> getDisponibilitaPerServizio(Long servizioId) {
        Optional<Servizio> byId = servizioRepository.findById(servizioId);

        if (byId.isEmpty())
            throw new ServizioNotFoundException("Servizio con id:" + servizioId + " non esistente");

        List<SlotPrenotazione> prenotazioni = slotPrenotazioneRepository
                .findByServizioIdAndPrenotatoFalseAndDataGreaterThanEqual(servizioId, LocalDate.now());

        List<SlotPrenotazioneResponse> body = new ArrayList<>();

        for(SlotPrenotazione sp : prenotazioni) {
            SlotPrenotazioneResponse r = new SlotPrenotazioneResponse();
            r.setData(sp.getData());
            r.setOraInizio(sp.getOraInizio());
            r.setOraFine(sp.getOraFine());

            body.add(r);
        }

        return body;

    }
}
