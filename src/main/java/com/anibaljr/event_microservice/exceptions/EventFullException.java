package com.anibaljr.event_microservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class EventFullException extends RuntimeException {
    EventFullException(String message) {
        super(message);
    }
    public EventFullException(){
        super("Evento está lotado.");;
    }
}
