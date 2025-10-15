package org.example.repository;

import org.example.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventRepository extends JpaRepository<Event,Long> {
    List<Event> findByOwnerEmail(String ownerEmail);
}