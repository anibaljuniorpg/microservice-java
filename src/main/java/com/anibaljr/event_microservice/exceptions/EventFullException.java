package com.anibaljr.event_microservice.exceptions;

public class EventFullException extends RuntimeException {
    EventFullException(String message) {
        super(message);
    }
    public EventFullException(){
        super("Evento está lotado.");;
    }
}
