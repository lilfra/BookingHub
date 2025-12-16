package com.bookinghub.bookinghub.service;

import com.bookinghub.bookinghub.dto.RegistrazioneUtenteRequest;
import com.bookinghub.bookinghub.entity.Utente;
import com.bookinghub.bookinghub.exception.EmailAlreadyRegisteredException;
import com.bookinghub.bookinghub.repository.UtenteRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.bookinghub.bookinghub.dto.ResponseRegistrazioneUtente;

import java.util.Optional;

@Service
public class UtenteService {

    private final UtenteRepository utenteRepository;
    private final PasswordEncoder passwordEncoder;

    public UtenteService(UtenteRepository repository, PasswordEncoder passwordEncoder) {
        this.utenteRepository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public ResponseRegistrazioneUtente registraUtente(RegistrazioneUtenteRequest request) {
        Optional<Utente> byEmail = utenteRepository.findByEmail(request.getEmail());

        if (byEmail.isPresent())
            throw new EmailAlreadyRegisteredException("L'email è già registrata");

        Utente newUser = new Utente(null,
                request.getNome(),
                request.getCognome(),
                request.getIndirizzo(),
                passwordEncoder.encode(request.getPassword()),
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

    public boolean setUtenteRuolo(Long id, Utente.RuoloUtente ruolo) {
        Optional<Utente> byId = utenteRepository.findById(id);

        if(byId.isEmpty())
            return false;

        Utente utente = byId.get();
        utente.setRuolo(ruolo);
        utenteRepository.save(utente);

        return true;
    }
}
