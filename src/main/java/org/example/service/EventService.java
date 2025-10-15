package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.model.Event;
import org.example.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    public Event create(Event e) {
        return eventRepository.save(e);
    }

    public List<Event> getByOwnerEmail(String email) {
        return eventRepository.findByOwnerEmail(email);
    }
}