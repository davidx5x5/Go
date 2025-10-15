package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.model.Event;
import org.example.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/events")
public class EventController {

    private final EventService service;

    @PostMapping
    public ResponseEntity<Event> createEvent(@RequestBody Event event,
                                      @AuthenticationPrincipal OAuth2User user) {
        ResponseEntity<Event> registration = checkAuth(user);
        if (registration != null) {
            return registration;
        }
        event.setOwnerEmail(user.getAttribute("email"));
        event.setName(user.getAttribute("name"));
        Event saved = service.create(event);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/me")
    public List<Event> myEvents(@AuthenticationPrincipal OAuth2User user) {
        ResponseEntity<Event> registration = checkAuth(user);
        if (registration != null) {
            return new ArrayList<>();
        }
        String email = user.getAttribute("email");
        return service.getByOwnerEmail(email);
    }

    private ResponseEntity<Event> checkAuth(OAuth2User user) {
        if (user == null) {
            System.out.println("Пользователь не авторизован, нужно зарегистрироваться");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return null;
    }
}