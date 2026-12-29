package com.anibaljr.event_microservice.repository;

import com.anibaljr.event_microservice.domain.Event;
import jakarta.annotation.Nonnull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, String> {
    @Nonnull
    Optional<Event> findById(@Nonnull String id);

    List<Event> findByDateGreaterThanEqualOrderByDate(LocalDate date);
}
