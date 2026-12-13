package com.mcod.parkinglot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class SpotUnavailableException extends InvalidStateException {

    public SpotUnavailableException(String message) {
        super(message);
    }
}
