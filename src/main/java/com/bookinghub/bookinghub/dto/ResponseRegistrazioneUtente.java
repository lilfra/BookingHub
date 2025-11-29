package com.bookinghub.bookinghub.dto;

import com.bookinghub.bookinghub.entity.Utente;
import lombok.Data;

@Data
public class ResponseRegistrazioneUtente {
    private Long id;
    private String nome;
    private String cognome;
    private String indirizzo;
    private String email;
    private Utente.RuoloUtente ruolo;
}
