package ro.example.lab8.demo;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import ro.example.lab8.model.Event;
import ro.example.lab8.model.Organizer;
import ro.example.lab8.repository.EventJpaRepository;
import ro.example.lab8.repository.OrganizerJpaRepository;

@Component
@Profile("one-to-many-demo")
public class OneToManyDemoRunner implements CommandLineRunner {

    private final EventJpaRepository eventRepository;
    private final OrganizerJpaRepository organizerRepository;

    public OneToManyDemoRunner(
            EventJpaRepository eventRepository,
            OrganizerJpaRepository organizerRepository
    ) {
        this.eventRepository = eventRepository;
        this.organizerRepository = organizerRepository;
    }


    @Override
    @Transactional
    public void run(String... args) {

        Event event = DemoEventData.getOrCreateEvent(eventRepository);

        Organizer organizer = event.getOrganizer();

        if (organizer == null) {
            organizer = organizerRepository.save(
                    new Organizer("Java Community")
            );

            event.setOrganizer(organizer);
            organizer.getEvents().add(event);

            eventRepository.save(event);
        }

        System.out.println("Organizer: " + organizer.getName());

        System.out.println("Events organized:");

        for (Event organizedEvent : organizer.getEvents()) {
            System.out.println(" - " + organizedEvent.getName());
        }
    }

}
