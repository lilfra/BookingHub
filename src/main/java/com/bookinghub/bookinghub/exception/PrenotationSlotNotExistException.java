package com.bookinghub.bookinghub.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class PrenotationSlotNotExistException extends RuntimeException {
    public PrenotationSlotNotExistException(String message) {
        super(message);
    }
}
