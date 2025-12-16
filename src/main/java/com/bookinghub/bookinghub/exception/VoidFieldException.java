package com.bookinghub.bookinghub.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class VoidFieldException extends RuntimeException {
    public VoidFieldException(String message) {
        super(message);
    }
}
