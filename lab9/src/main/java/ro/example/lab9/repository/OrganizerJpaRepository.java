
package ro.example.lab9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab9.model.Organizer;

public interface OrganizerJpaRepository extends JpaRepository<Organizer, Long> {
}
