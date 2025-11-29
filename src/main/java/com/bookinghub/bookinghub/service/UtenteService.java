package com.bookinghub.bookinghub.service;

import com.bookinghub.bookinghub.dto.RegistrazioneUtenteRequest;
import com.bookinghub.bookinghub.entity.Utente;
import com.bookinghub.bookinghub.exception.EmailAlreadyRegisteredException;
import com.bookinghub.bookinghub.repository.UtenteRepository;
import org.springframework.stereotype.Service;
import com.bookinghub.bookinghub.dto.ResponseRegistrazioneUtente;

import java.util.Optional;

@Service
public class UtenteService {

    private final UtenteRepository utenteRepository;

    public UtenteService(UtenteRepository repository) {
        this.utenteRepository = repository;
    }

    public ResponseRegistrazioneUtente registraUtente(RegistrazioneUtenteRequest request) {
        Optional<Utente> byEmail = utenteRepository.findByEmail(request.getEmail());

        if (byEmail.isPresent())
            throw new EmailAlreadyRegisteredException("L'email è già registrata");

        Utente newUser = new Utente(null,
                request.getNome(),
                request.getCognome(),
                request.getIndirizzo(),
                request.getPassword(),
                request.getEmail(),
                Utente.RuoloUtente.USER
        );
        Utente createdUser = utenteRepository.save(newUser);
        ResponseRegistrazioneUtente r = new ResponseRegistrazioneUtente();

        r.setId(createdUser.getId());
        r.setNome(createdUser.getNome());
        r.setCognome(createdUser.getCognome());
        r.setEmail(createdUser.getEmail());
        r.setIndirizzo(createdUser.getIndirizzo());
        r.setRuolo(createdUser.getRuolo());

        return r;
    }
}
