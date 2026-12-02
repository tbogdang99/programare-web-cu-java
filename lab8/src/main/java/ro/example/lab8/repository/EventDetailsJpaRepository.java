
package ro.example.lab8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab8.model.EventDetails;

import java.util.Optional;

public interface EventDetailsJpaRepository
        extends JpaRepository<EventDetails, Long> {

    Optional<EventDetails> findByEvent_Id(Long eventId);
}
