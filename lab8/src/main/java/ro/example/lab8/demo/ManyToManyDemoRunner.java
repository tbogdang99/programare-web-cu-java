package ro.example.lab8.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ro.example.lab8.model.Event;
import ro.example.lab8.model.Participant;
import ro.example.lab8.repository.EventJpaRepository;
import ro.example.lab8.repository.ParticipantJpaRepository;

@Component
@Profile("many-to-many-demo")
public class ManyToManyDemoRunner implements CommandLineRunner {

    private final EventJpaRepository eventRepository;
    private final ParticipantJpaRepository participantRepository;

    public ManyToManyDemoRunner(
            EventJpaRepository eventRepository,
            ParticipantJpaRepository participantRepository
    ) {
        this.eventRepository = eventRepository;
        this.participantRepository = participantRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {

        Event event = DemoEventData.getOrCreateEvent(eventRepository);

        if (event.getParticipants().isEmpty()) {

            Participant alice = participantRepository.save(
                    new Participant("Alice Johnson", "alice@example.com")
            );

            Participant bob = participantRepository.save(
                    new Participant("Bob Smith", "bob@example.com")
            );

            event.getParticipants().add(alice);
            event.getParticipants().add(bob);

            alice.getEvents().add(event);
            bob.getEvents().add(event);

            eventRepository.saveAndFlush(event);

            System.out.println("Participants associated with event.");
        } else {
            System.out.println("Event already has participants.");
        }

        System.out.println("Event: " + event.getName());
        System.out.println("Participants:");

        for (Participant participant : event.getParticipants()) {

            System.out.println(" - " + participant.getName());

            System.out.println("   Attends events:");

            for (Event attendedEvent : participant.getEvents()) {
                System.out.println("   - " + attendedEvent.getName());
            }
        }
    }
}
