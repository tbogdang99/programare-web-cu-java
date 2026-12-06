
package ro.example.lab9.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.example.lab9.exception.EventNotFoundException;
import ro.example.lab9.model.Event;
import ro.example.lab9.model.EventStatus;
import ro.example.lab9.repository.EventJpaRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class EventService {

    private final EventJpaRepository eventRepository;

    public EventService(EventJpaRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public List<String> getCategories() {
        List<String> categories = new ArrayList<>();

        for (Event event : eventRepository.findAll()) {
            if (!categories.contains(event.getCategory())) {
                categories.add(event.getCategory());
            }
        }

        return categories;
    }

    public Event addEvent(Event event) {
        // A new event should receive an ID from PostgreSQL.
        event.setId(null);

        if (event.getStatus() == null) {
            event.setStatus(EventStatus.PLANNED);
        }

        return eventRepository.save(event);
    }

    public Map<String, Integer> getSummary() {
        return Map.of(
                "totalEvents", getAllEvents().size(),
                "totalCategories", getCategories().size()
        );
    }

    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    public List<Event> getEventsByCategory(String category) {
        return eventRepository.findByCategoryIgnoreCase(category);
    }


    public List<Event> getEventsByCategoryAndStatus(
            String category,
            EventStatus status
    ) {
        return eventRepository.findByCategoryIgnoreCaseAndStatus(
                category,
                status
        );
    }

    public Event updateEvent(Long id, Event updatedEvent) {
        Event existingEvent = eventRepository.findById(id)
                .orElse(null);

        if (existingEvent == null) {
            return null;
        }

        existingEvent.setName(updatedEvent.getName());
        existingEvent.setCategory(updatedEvent.getCategory());

        return eventRepository.save(existingEvent);
    }

    public boolean deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            return false;
        }

        eventRepository.deleteById(id);
        return true;
    }


    // Exercise 2.1: JPQL - search events by name
    public List<Event> searchEventsByName(String keyword) {
        return eventRepository.searchByName(keyword);
    }


    // Exercise 2.2: Native SQL - count events by category
    public long countEventsByCategory(String category) {
        return eventRepository.countEventsByCategory(category);
    }

    // Exercise 3: Activate a planned event
    @Transactional
    public boolean activateEvent(Long id) {
        int updatedRows = eventRepository.updateEventStatus(
                id,
                EventStatus.PLANNED,
                EventStatus.ACTIVE
        );

        return updatedRows > 0;
    }


}
