package com.bookinghub.bookinghub.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class SlotPrenotazioneResponse {

    private LocalDate data;
    private LocalTime oraInizio;
    private LocalTime oraFine;

}
