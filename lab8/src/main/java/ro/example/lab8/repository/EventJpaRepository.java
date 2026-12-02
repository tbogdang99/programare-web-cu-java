package ro.example.lab8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.lab8.model.Event;

public interface EventJpaRepository extends JpaRepository<Event, Long> {
}
