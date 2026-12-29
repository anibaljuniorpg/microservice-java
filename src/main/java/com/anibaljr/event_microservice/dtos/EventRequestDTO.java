package com.anibaljr.event_microservice.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public record EventRequestDTO (int maxParticipants, int registeredParticipants, @JsonFormat(pattern = "dd/MM/yyyy") LocalDate date, String title, String description){
}
