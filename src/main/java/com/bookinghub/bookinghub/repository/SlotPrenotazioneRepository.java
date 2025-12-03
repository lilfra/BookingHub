package com.bookinghub.bookinghub.repository;

import com.bookinghub.bookinghub.entity.SlotPrenotazione;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SlotPrenotazioneRepository extends JpaRepository<SlotPrenotazione, Long> {

    List<SlotPrenotazione> findByServizioIdAndPrenotatoFalse(Long servizioId);
    List<SlotPrenotazione> findByServizioIdAndPrenotatoFalseAndDataGreaterThanEqual(Long servizioId, LocalDate data);

}
