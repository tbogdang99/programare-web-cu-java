package ro.example.lab9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab9.model.Participant;

public interface ParticipantJpaRepository
        extends JpaRepository<Participant, Long> {
}
