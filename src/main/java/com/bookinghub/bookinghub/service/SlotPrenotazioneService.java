package com.bookinghub.bookinghub.service;

import com.bookinghub.bookinghub.dto.PrenotationResponse;
import com.bookinghub.bookinghub.dto.SlotPrenotazioneResponse;
import com.bookinghub.bookinghub.entity.Servizio;
import com.bookinghub.bookinghub.entity.SlotPrenotazione;
import com.bookinghub.bookinghub.entity.Utente;
import com.bookinghub.bookinghub.exception.PrenotationSlotNotExistException;
import com.bookinghub.bookinghub.exception.ServizioNotFoundException;
import com.bookinghub.bookinghub.exception.SlotAlreadyBookedException;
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
                .findByServizio_IdAndPrenotatoFalseAndDataGreaterThanEqual(servizioId, LocalDate.now());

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

    public PrenotationResponse prenotaSlot(Long servizioId, Long slotId, Utente utente) {
        Optional<Servizio> servizioById = servizioRepository.findById(servizioId);
        Optional<SlotPrenotazione> slotById = slotPrenotazioneRepository.findById(slotId);

        if (servizioById.isEmpty())
            throw new ServizioNotFoundException("Servizio non trovato!");

        if (slotById.isEmpty())
            throw new PrenotationSlotNotExistException("Slot prenotazione non disponibile o inesistente");

        SlotPrenotazione slot = slotById.get();

        if (!servizioId.equals(slot.getServizio().getId()))
            throw new ServizioNotFoundException("Servizio non trovato");

        if (slot.isPrenotato())
            throw new SlotAlreadyBookedException("Slot già prenotato");

        slot.setPrenotato(true);
        slot.setUtente(utente);
        slotPrenotazioneRepository.save(slot);

        PrenotationResponse prenotationResponse = new PrenotationResponse();

        prenotationResponse.setIdSlot(slot.getId());
        prenotationResponse.setNomeServizio(slot.getServizio().getNome());
        prenotationResponse.setUtenteEmail(slot.getUtente().getEmail());
        prenotationResponse.setData(slot.getData());
        prenotationResponse.setOraInizio(slot.getOraInizio());
        prenotationResponse.setOraFine(slot.getOraFine());

        return prenotationResponse;
    }
}
