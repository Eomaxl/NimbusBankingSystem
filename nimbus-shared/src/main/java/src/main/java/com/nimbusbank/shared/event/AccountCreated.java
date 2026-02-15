package src.main.java.com.nimbusbank.shared.event;

import java.time.LocalDateTime;
import java.util.UUID;
import com.nimbusbank.shared.event.DomainEvent;

public record AccountCreated(
        UUID eventId,
        UUID aggregateId,
        String eventType,
        LocalDateTime occuredAt,
        int version,
        UUID accountId,
        UUID customerId,
        String accountNumber,
        String accountType,
        String currency
) implements DomainEvent {
    public AccountCreated(UUID accountId, UUID customerId, String accountNumber, String accountType, String currency){
        this(
                UUID.randomUUID(),
                accountId,
                "AccountCreated",
                LocalDateTime.now(),
                1,
                accountId,
                customerId,
                accountNumber,
                accountType,
                currency
        );
    }
}