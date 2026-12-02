
package ro.example.lab8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab8.model.Organizer;

public interface OrganizerJpaRepository extends JpaRepository<Organizer, Long> {
}
