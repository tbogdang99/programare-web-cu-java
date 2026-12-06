
package ro.example.lab9.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.example.lab9.service.BonusTransactionService;
import ro.example.lab9.service.EventTransactionService;

import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class EventTransactionController {

    private final EventTransactionService transactionService;
    private final BonusTransactionService bonusTransactionService;

    public EventTransactionController(
            EventTransactionService transactionService,
            BonusTransactionService bonusTransactionService) {
        this.transactionService = transactionService;
        this.bonusTransactionService = bonusTransactionService;
    }

    // Exercise 4: COMMIT and ROLLBACK
    @PostMapping("/events")
    public ResponseEntity<Map<String, Long>> createEventWithDetails(
            @RequestParam(defaultValue = "false")
            boolean simulateFailure) {

        Long eventId = transactionService
                .createEventWithDetails(simulateFailure);

        return ResponseEntity.ok(Map.of("eventId", eventId));
    }

    // Bonus: REQUIRED vs REQUIRES_NEW
    @PostMapping("/propagation")
    public void demonstratePropagation() {
        bonusTransactionService.demonstratePropagation();
    }
}
