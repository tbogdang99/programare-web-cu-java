package ro.example.lab8.exception;

public class EventNotFoundException extends RuntimeException {

    public EventNotFoundException(Long id) {
        super("Event with ID " + id + " was not found");
    }
}