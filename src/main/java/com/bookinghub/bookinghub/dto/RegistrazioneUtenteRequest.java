package com.bookinghub.bookinghub.dto;

import lombok.Data;

@Data
public class RegistrazioneUtenteRequest {
    private String nome;
    private String cognome;
    private String indirizzo;
    private String email;
    private String password;
}
