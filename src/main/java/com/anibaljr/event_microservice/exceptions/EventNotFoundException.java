package com.anibaljr.event_microservice.exceptions;

public class EventNotFoundException extends RuntimeException {
    public EventNotFoundException() {
        super("Evento não encontrado");
    }
    EventNotFoundException(String message) {
        super(message);
    }
}
