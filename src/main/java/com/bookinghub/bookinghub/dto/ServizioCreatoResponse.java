package com.bookinghub.bookinghub.dto;

import lombok.Data;

@Data
public class ServizioCreatoResponse {

    private Long servizioId;
    private String nome;
    private String descrizione;
    private String localita;

}
