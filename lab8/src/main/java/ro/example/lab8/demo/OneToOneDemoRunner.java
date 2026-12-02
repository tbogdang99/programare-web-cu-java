package ro.example.lab8.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import ro.example.lab8.model.Event;
import ro.example.lab8.model.EventDetails;
import ro.example.lab8.repository.EventJpaRepository;
import ro.example.lab8.repository.EventDetailsJpaRepository;

import java.util.Optional;

@Component
@Profile("one-to-one-demo")
public class OneToOneDemoRunner implements CommandLineRunner {

    private final EventJpaRepository eventRepository;
    private final EventDetailsJpaRepository detailsRepository;

    public OneToOneDemoRunner(
            EventJpaRepository eventRepository,
            EventDetailsJpaRepository detailsRepository
    ) {
        this.eventRepository = eventRepository;
        this.detailsRepository = detailsRepository;
    }

    @Override
    public void run(String... args) {

        Event event = DemoEventData.getOrCreateEvent(eventRepository);

        Optional<EventDetails> existingDetails =
                detailsRepository.findByEvent_Id(event.getId());

        EventDetails details;

        if (existingDetails.isPresent()) {
            details = existingDetails.get();
            System.out.println("Event details already exist.");
        } else {
            details = new EventDetails(
                    "Bucharest",
                    "Advanced workshop about PostgreSQL",
                    event
            );

            details = detailsRepository.save(details);
            System.out.println("Event details created.");
        }

        System.out.println("Event: " + details.getEvent().getName());
        System.out.println("Location: " + details.getLocation());
        System.out.println("Description: " + details.getDescription());
    }
}
