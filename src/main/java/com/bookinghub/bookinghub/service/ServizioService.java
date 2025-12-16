package com.bookinghub.bookinghub.service;

import com.bookinghub.bookinghub.dto.CreazioneServizioRequest;
import com.bookinghub.bookinghub.dto.DettagliServizioResponse;
import com.bookinghub.bookinghub.dto.ServizioCreatoResponse;
import com.bookinghub.bookinghub.dto.ServizioEliminatoResponse;
import com.bookinghub.bookinghub.entity.Servizio;
import com.bookinghub.bookinghub.exception.ServizioConPrenotazioniAttiveException;
import com.bookinghub.bookinghub.exception.ServizioNotFoundException;
import com.bookinghub.bookinghub.exception.VoidFieldException;
import com.bookinghub.bookinghub.repository.ServizioRepository;
import com.bookinghub.bookinghub.repository.SlotPrenotazioneRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ServizioService {

    private final ServizioRepository servizioRepository;
    private final SlotPrenotazioneRepository slotPrenotazioneRepository;

    public ServizioService(ServizioRepository servizioRepository, SlotPrenotazioneRepository slotPrenotazioneRepository) {
        this.servizioRepository = servizioRepository;
        this.slotPrenotazioneRepository = slotPrenotazioneRepository;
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

    public ServizioCreatoResponse creaServizio(CreazioneServizioRequest request) {
        String nome = request.getNome();
        String descrzione = request.getDescrizione();
        String localita = request.getLocalita();

        if (nome.isEmpty() | descrzione.isEmpty() | localita.isEmpty())
            throw new VoidFieldException("Campo vuoto non permesso, inserire tutti i dati");

        Servizio s = new Servizio(nome, descrzione, localita);

        Long id = servizioRepository.save(s).getId();

        ServizioCreatoResponse response = new ServizioCreatoResponse();
        response.setServizioId(id);
        response.setNome(nome);
        response.setDescrizione(descrzione);
        response.setLocalita(localita);

        return response;
    }

    public ServizioCreatoResponse updateServizio(Long id, CreazioneServizioRequest request) {
        Optional<Servizio> byId = servizioRepository.findById(id);
        String nome = request.getNome();
        String descrzione = request.getDescrizione();
        String localita = request.getLocalita();

        if(byId.isEmpty())
            throw new ServizioNotFoundException("Servizio con id:" + id + " inesistente");

        if (nome.isEmpty() | descrzione.isEmpty() | localita.isEmpty())
            throw new VoidFieldException("Campo vuoto non permesso, inserire tutti i dati");

        Servizio s = byId.get();
        s.setNome(request.getNome());
        s.setDescrizione(request.getDescrizione());
        s.setLocalita(request.getLocalita());

        servizioRepository.save(s);

        ServizioCreatoResponse response = new ServizioCreatoResponse();
        response.setServizioId(s.getId());
        response.setNome(s.getNome());
        response.setDescrizione(s.getDescrizione());
        response.setLocalita(s.getLocalita());

        return response;
    }

    public ServizioEliminatoResponse deleteServizio(Long id) {
        Servizio s = servizioRepository.findById(id)
                .orElseThrow(() -> new ServizioNotFoundException("Servizio con id " + id + "non trovato"));

        boolean hasSlot = slotPrenotazioneRepository.existsByServizio_IdAndPrenotatoTrue(s.getId());

        if(hasSlot)
            throw new ServizioConPrenotazioniAttiveException("Il servizio non può essere eliminato finchè ci sono prenotazioni ancora attive!");

        ServizioEliminatoResponse response = new ServizioEliminatoResponse();

        response.setIdServizio(id);
        response.setMessage("Servizio eliminato correttamente");

        servizioRepository.delete(s);

        return response;
    }
}
