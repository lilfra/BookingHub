package com.bookinghub.bookinghub.service;

import com.bookinghub.bookinghub.dto.LoginRequest;
import com.bookinghub.bookinghub.dto.ResponseLogin;
import com.bookinghub.bookinghub.entity.Utente;
import com.bookinghub.bookinghub.exception.AuthFailedException;
import com.bookinghub.bookinghub.repository.UtenteRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UtenteRepository utenteRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    public AuthService(UtenteRepository utenteRepository, PasswordEncoder passwordEncoder, JWTService jwtService) {
        this.utenteRepository = utenteRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public ResponseLogin login(LoginRequest loginRequest) {
        String loginEmail = loginRequest.getEmail();
        String passwordInserita = loginRequest.getPassword();
        Optional<Utente> utente = utenteRepository.findByEmail(loginEmail);

        if (utente.isEmpty()) {
            throw new AuthFailedException("Credenziali non valide, riprova!");
        }

        Utente utenteAuth = utente.get();
        Long idUtente = utenteAuth.getId();
        String email = utenteAuth.getEmail();
        Utente.RuoloUtente ruolo = utenteAuth.getRuolo();
        String passwordReale = utenteAuth.getPassword();

        if(!passwordEncoder.matches(passwordInserita, passwordReale)){
            throw new AuthFailedException("Password errata!");
        }

        ResponseLogin responseLogin = new ResponseLogin();
        responseLogin.setToken(jwtService.generateToken(utenteAuth));
        responseLogin.setTokenType("Bearer");
        responseLogin.setIdUtente(idUtente);
        responseLogin.setEmail(email);
        responseLogin.setRuolo(ruolo);

        return responseLogin;
    }
}
