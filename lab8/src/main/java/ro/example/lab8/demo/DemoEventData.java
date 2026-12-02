package ro.example.lab8.demo;

import ro.example.lab8.model.Event;
import ro.example.lab8.repository.EventJpaRepository;

public final class DemoEventData {

    private static final String DEMO_EVENT_NAME =
            "JPA Relationships Demo";

    private DemoEventData() {
    }

    public static Event getOrCreateEvent(
            EventJpaRepository eventRepository
    ) {
        for (Event event : eventRepository.findAll()) {
            if (DEMO_EVENT_NAME.equals(event.getName())) {
                return event;
            }
        }

        Event event = new Event(
                null,
                DEMO_EVENT_NAME,
                "Technology"
        );

        return eventRepository.save(event);
    }
}
