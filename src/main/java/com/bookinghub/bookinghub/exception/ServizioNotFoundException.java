package com.bookinghub.bookinghub.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ServizioNotFoundException extends RuntimeException {
    public ServizioNotFoundException(String message) {
        super(message);
    }
}
