package com.bookinghub.bookinghub.repository;

import com.bookinghub.bookinghub.entity.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtenteRepository extends JpaRepository<Utente, Long> {

    Optional<Utente> findByEmail(String email);
    Optional<Utente> findById(Long id);
}
