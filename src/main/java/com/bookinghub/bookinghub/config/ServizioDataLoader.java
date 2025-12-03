package com.bookinghub.bookinghub.config;

import com.bookinghub.bookinghub.entity.Servizio;
import com.bookinghub.bookinghub.repository.ServizioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

@Configuration
public class ServizioDataLoader {

    @Bean
    @Order(1)
    public CommandLineRunner initServizi(ServizioRepository repository) {
        return args -> {
            repository.save(new Servizio("Cena romantica",
                    "Cena romantica per due persone al ristorante da Gino",
                    "Napoli"));
            repository.save(new Servizio("Partita di calcio amichevole",
                    "partita 5vs5",
                    "Milano"));
            repository.save(new Servizio("Escape Room Horror", "Stanza tematica horror in cui bisogns risolvere un'enigma", "Nola"));
        };
    }
}
