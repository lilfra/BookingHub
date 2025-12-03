package com.bookinghub.bookinghub.config;

import com.bookinghub.bookinghub.entity.Servizio;
import com.bookinghub.bookinghub.entity.SlotPrenotazione;
import com.bookinghub.bookinghub.repository.ServizioRepository;
import com.bookinghub.bookinghub.repository.SlotPrenotazioneRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

import java.time.LocalDate;

@Configuration
public class SlotPrenotazioneDataLoader {

    @Bean
    @Order(2)
    public CommandLineRunner initSlotPrenotazione(ServizioRepository servizioRepository, SlotPrenotazioneRepository slotPrenotazioneRepository) {
        return args -> {
            var servizi = servizioRepository.findAll();
            var oggi = LocalDate.now();
            int giorni = 7;

            for (Servizio s: servizi) {
                for (int i=0; i<giorni; i++){
                    var data = oggi.plusDays(i);
                    SlotPrenotazione slot = new SlotPrenotazione(
                      s, data, java.time.LocalTime.of(20, 0), java.time.LocalTime.of(22, 0)
                    );

                    slotPrenotazioneRepository.save(slot);
                }
            }
        };
    }

}
