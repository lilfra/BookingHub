package com.bookinghub.bookinghub.config;

import com.bookinghub.bookinghub.dto.ErrorResponse;
import com.bookinghub.bookinghub.exception.EmailAlreadyRegisteredException;
import com.bookinghub.bookinghub.exception.ServizioConPrenotazioniAttiveException;
import com.bookinghub.bookinghub.exception.ServizioNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ServizioNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleServizioNotFound(ServizioNotFoundException ex) {
        com.bookinghub.bookinghub.dto.ErrorResponse body = new ErrorResponse();

        body.setStatus(HttpStatus.NOT_FOUND.value());
        body.setMessage(ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(EmailAlreadyRegisteredException.class)
    public ResponseEntity<ErrorResponse> handleEmailAlreadyRegistered(EmailAlreadyRegisteredException ex) {
        ErrorResponse body = new ErrorResponse();

        body.setStatus(HttpStatus.BAD_REQUEST.value());
        body.setMessage(ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(ServizioConPrenotazioniAttiveException.class)
    public ResponseEntity<ErrorResponse> handleServizioConPrenotazioniAttive(ServizioConPrenotazioniAttiveException ex) {
        ErrorResponse body = new ErrorResponse();
        body.setStatus(HttpStatus.BAD_REQUEST.value());       // QUI decidi tu: BAD_REQUEST o CONFLICT
        body.setMessage(ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}
