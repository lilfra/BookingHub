package com.bookinghub.bookinghub.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "slot_prenotazione")
@Getter
@Setter
@ToString
public class SlotPrenotazione {

    @Id
    @GeneratedValue
    private Long id;
    @ManyToOne
    @JoinColumn(name = "servizio_id", nullable = false)
    private Servizio servizio;
    private LocalDate data;
    private LocalTime oraInizio;
    private LocalTime oraFine;
    private boolean prenotato;
    @ManyToOne
    @JoinColumn(name = "utente_id")
    private Utente utente;

    protected SlotPrenotazione() {}

    public SlotPrenotazione(Servizio servizio, LocalDate data, LocalTime oraInizio, LocalTime oraFine) {
        this.servizio = servizio;
        this.data = data;
        this.oraInizio = oraInizio;
        this.oraFine = oraFine;
        this.prenotato = false;
    }

}
