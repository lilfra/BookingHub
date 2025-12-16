package com.bookinghub.bookinghub.repository;

import com.bookinghub.bookinghub.entity.SlotPrenotazione;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SlotPrenotazioneRepository extends JpaRepository<SlotPrenotazione, Long> {

    List<SlotPrenotazione> findByServizio_IdAndPrenotatoFalse(Long servizioId);
    List<SlotPrenotazione> findByServizio_IdAndPrenotatoFalseAndDataGreaterThanEqual(Long servizioId, LocalDate data);
    boolean existsByServizio_IdAndPrenotatoTrue(Long servizioId);

}
