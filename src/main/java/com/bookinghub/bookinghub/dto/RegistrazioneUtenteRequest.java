package com.bookinghub.bookinghub.dto;

import lombok.Data;

@Data
public class RegistrazioneUtenteRequest {
    private String nome;
    private String cognome;
    private String indirizzo;
    private String email;
    private String password;

    public RegistrazioneUtenteRequest(String nome, String cognome, String indirizzo, String email, String password) {
        this.nome = nome;
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        this.email = email;
        this.password = password;
    }
}
