package com.bookinghub.bookinghub.config;

import com.bookinghub.bookinghub.dto.RegistrazioneUtenteRequest;
import com.bookinghub.bookinghub.entity.Utente;
import com.bookinghub.bookinghub.service.UtenteService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

@Configuration
public class UtenteAdminDataLoader {

    @Bean
    @Order(3)
    public CommandLineRunner initUtenteAdmin(UtenteService utenteService) {
       return args -> {
           utenteService.registraUtente(new RegistrazioneUtenteRequest("Francesco", "De Vito", "Via XX Settembre 94", "francesco@gmail.com", "ciaosonoNuovo10"));
           utenteService.setUtenteRuolo((long) 1, Utente.RuoloUtente.ADMIN);
        };
    }

}
