package com.bookinghub.bookinghub.dto;

import com.bookinghub.bookinghub.entity.Utente;
import lombok.Data;

@Data
public class ResponseLogin {

    private String token;
    private String tokenType;
    private Long idUtente;
    private String email;
    private Utente.RuoloUtente ruolo;

}
