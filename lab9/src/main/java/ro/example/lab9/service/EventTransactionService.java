
package ro.example.lab9.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.example.lab9.model.Event;
import ro.example.lab9.model.EventDetails;
import ro.example.lab9.model.EventStatus;
import ro.example.lab9.repository.EventJpaRepository;
import ro.example.lab9.repository.EventDetailsJpaRepository;

@Service
public class EventTransactionService {

    private final EventJpaRepository eventRepository;
    private final EventDetailsJpaRepository detailsRepository;

    public EventTransactionService(
            EventJpaRepository eventRepository,
            EventDetailsJpaRepository detailsRepository) {
        this.eventRepository = eventRepository;
        this.detailsRepository = detailsRepository;
    }

    // Exercise 4: Transaction and rollback
    @Transactional
    public Long createEventWithDetails(boolean simulateFailure) {

        Event event = new Event();
        event.setName(simulateFailure
                ? "Rollback Demo Event"
                : "Successful Transaction Event");
        event.setCategory("Technology");
        event.setStatus(EventStatus.PLANNED);

        event = eventRepository.saveAndFlush(event);

        EventDetails details = new EventDetails(
                "Bucharest",
                "Transaction demonstration",
                event
        );

        detailsRepository.saveAndFlush(details);

        // Simulate an error after both INSERT operations
        if (simulateFailure) {
            throw new IllegalStateException(
                    "Simulated failure - transaction rolled back!"
            );
        }

        return event.getId();
    }
}
