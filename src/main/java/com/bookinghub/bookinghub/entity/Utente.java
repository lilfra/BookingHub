package com.bookinghub.bookinghub.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "utente")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Utente {

    @Id
    @GeneratedValue
    private Long id;
    private String nome;
    private String cognome;
    private String indirizzo;
    private String password;
    private String email;

    @Enumerated(EnumType.STRING)
    private RuoloUtente ruolo = RuoloUtente.USER;

    public enum RuoloUtente {
        USER,
        ADMIN
    }
}
