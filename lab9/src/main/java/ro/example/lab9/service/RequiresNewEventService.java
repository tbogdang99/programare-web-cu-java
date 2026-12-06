
package ro.example.lab9.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ro.example.lab9.model.Event;
import ro.example.lab9.model.EventStatus;
import ro.example.lab9.repository.EventJpaRepository;

@Service
public class RequiresNewEventService {

    private final EventJpaRepository eventRepository;

    public RequiresNewEventService(
            EventJpaRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // Bonus: Independent transaction
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void createInnerEvent() {

        Event event = new Event();
        event.setName("Bonus Inner Event");
        event.setCategory("Transactions");
        event.setStatus(EventStatus.PLANNED);

        eventRepository.saveAndFlush(event);
    }
}
