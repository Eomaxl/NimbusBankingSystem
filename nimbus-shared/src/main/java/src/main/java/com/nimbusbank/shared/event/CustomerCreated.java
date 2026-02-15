pacakge com.nimbusbank.shared.event;

import java.util.UUID;
import java.time.LocalDateTime;

public record CustomerCreated (
        UUID eventId,
        UUID aggregateId,
        String eventType,
        LocalDateTime occurredAt,
        int version,
        UUID customerId,
        String email,
        String phoneNumber
) implements DomainEvent {
    public CustomerCreated(UUID customerId, String email, String phoneNumber) {
        this(
                UUID.randomUUID(),
                customerId,
                "CustomerCreated",
                LocalDateTime.now(),
                1,
                customerId,
                email,
                phoneNumber
        );
    }
}