
package ro.example.lab9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.example.lab9.model.Event;
import ro.example.lab9.model.EventStatus;

import java.util.List;

public interface EventJpaRepository extends JpaRepository<Event, Long> {

    // Exercise 1: Derived Query Methods

    List<Event> findByCategoryIgnoreCase(String category);

    List<Event> findByCategoryIgnoreCaseAndStatus(
            String category,
            EventStatus status
    );

    // Exercise 2.1: JPQL - search events by name

    @Query("""
            SELECT e FROM Event e
            WHERE LOWER(e.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<Event> searchByName(@Param("keyword") String keyword);


    // Exercise 2.2: Native SQL - count events by category
    @Query(
            value = """
                SELECT COUNT(*)
                FROM events
                WHERE LOWER(category) = LOWER(:category)
                """,
            nativeQuery = true
    )
    long countEventsByCategory(
            @Param("category") String category
    );

    // Exercise 3: @Modifying - update event status
    @Modifying(clearAutomatically = true)
    @Query("""
            UPDATE Event e
            SET e.status = :newStatus
            WHERE e.id = :id
              AND e.status = :oldStatus
            """)
    int updateEventStatus(
            @Param("id") Long id,
            @Param("oldStatus") EventStatus oldStatus,
            @Param("newStatus") EventStatus newStatus
    );

}
