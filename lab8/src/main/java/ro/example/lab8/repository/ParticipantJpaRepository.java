package ro.example.lab8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab8.model.Participant;

public interface ParticipantJpaRepository
        extends JpaRepository<Participant, Long> {
}
