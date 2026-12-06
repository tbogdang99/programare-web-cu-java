
package ro.example.lab9.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.example.lab9.model.Event;
import ro.example.lab9.model.EventStatus;
import ro.example.lab9.repository.EventJpaRepository;

@Service
public class BonusTransactionService {

    private final EventJpaRepository eventRepository;
    private final RequiresNewEventService requiresNewEventService;

    public BonusTransactionService(
            EventJpaRepository eventRepository,
            RequiresNewEventService requiresNewEventService) {
        this.eventRepository = eventRepository;
        this.requiresNewEventService = requiresNewEventService;
    }

    // Bonus: REQUIRED vs REQUIRES_NEW
    @Transactional
    public void demonstratePropagation() {

        // 1. Save an event in the outer transaction (REQUIRED)
        Event outerEvent = new Event();
        outerEvent.setName("Bonus Outer Event");
        outerEvent.setCategory("Transactions");
        outerEvent.setStatus(EventStatus.PLANNED);

        eventRepository.saveAndFlush(outerEvent);

        // 2. Start a separate transaction (REQUIRES_NEW)
        requiresNewEventService.createInnerEvent();

        // 3. Simulate a failure in the outer transaction
        throw new IllegalStateException(
                "Outer transaction failed - ROLLBACK!"
        );
    }
}
