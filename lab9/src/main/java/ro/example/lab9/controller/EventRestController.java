package ro.example.lab9.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.example.lab9.model.Event;
import ro.example.lab9.model.EventStatus;
import ro.example.lab9.service.EventService;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EventRestController {

    private final EventService eventService;

    public EventRestController(EventService eventService) {
        this.eventService = eventService;
    }


    @GetMapping("/events/summary")
    public Map<String, Integer> getSummary() {
        return eventService.getSummary();
    }


    @GetMapping("/events/{id}")
    public ResponseEntity<Event> getEventById(
            @PathVariable("id") Long id) {

        Event event = eventService.getEventById(id);

        return ResponseEntity.ok(event);
    }

    @GetMapping("/events")
    public List<Event> getAllEvents(
            @RequestParam(value = "category", required = false)
            String category,
            @RequestParam(value = "status", required = false)
            EventStatus status,
            @RequestParam(value = "keyword", required = false)
            String keyword) {

        // Exercise 2: JPQL search by name
        if (keyword != null && !keyword.isBlank()) {
            return eventService.searchEventsByName(keyword);
        }

        // Exercise 1: Derived Query Methods
        if (category == null || category.isBlank()) {
            return eventService.getAllEvents();
        }

        if (status != null) {
            return eventService.getEventsByCategoryAndStatus(
                    category, status
            );
        }

        return eventService.getEventsByCategory(category);
    }



    @GetMapping("/categories")
    public List<String> getCategories() {
        return eventService.getCategories();
    }



    @PostMapping(
            value = "/events",
            consumes = "application/json"
    )
    public ResponseEntity<Event> createEvent(
            @Valid @RequestBody Event event) {

        Event createdEvent = eventService.addEvent(event);

        URI location = URI.create(
                "/api/events/" + createdEvent.getId()
        );

        return ResponseEntity
                .created(location)
                .body(createdEvent);
    }



    @PutMapping(
            value = "/events/{id}",
            consumes = "application/json"
    )
    public ResponseEntity<Event> updateEvent(
            @PathVariable("id") Long id,
            @Valid @RequestBody Event updatedEvent) {

        Event event = eventService.updateEvent(id, updatedEvent);

        if (event == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(event);
    }



    @DeleteMapping("/events/{id}")
    public ResponseEntity<Void> deleteEvent(
            @PathVariable("id") Long id) {

        boolean deleted = eventService.deleteEvent(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }



    @GetMapping("/client-info")
    public Map<String, String> getClientInfo(
            @RequestHeader(
                    value = "X-Client",
                    defaultValue = "unknown"
            ) String client) {

        return Map.of("client", client);
    }


    // Exercise 2.2: Native SQL - count events by category
    @GetMapping("/events/count")
    public Map<String, Long> countEventsByCategory(
            @RequestParam("category") String category) {

        long count = eventService.countEventsByCategory(category);

        return Map.of("count", count);
    }


    // Exercise 3: Activate a planned event
    @PatchMapping("/events/{id}/activate")
    public ResponseEntity<Map<String, Boolean>> activateEvent(
            @PathVariable Long id) {

        boolean activated = eventService.activateEvent(id);

        return ResponseEntity.ok(
                Map.of("activated", activated)
        );
    }
}
