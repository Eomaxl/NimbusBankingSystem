pacakge com.nimbusbank.shared.event;

import java.util.UUID;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import com.nimbusbank.shared.event.DomainEvent;

public record BalanceUpdated(
        UUID eventId,
        UUID aggregateId,
        String eventType,
        LocalDateTime occurredAt,
        int version,
        UUID accountId,
        BigDecimal previousBalance,
        BigDecimal newBalance,
        UUID transactionId
) implements DomainEvent {
    public BalanceUpdated(UUID accountId, BigDecimal previousBalance, BigDecimal newBalance, UUID transactionId){
        this(
                UUID.randomUUID(),
                accountId,
                "BalanceUpdated",
                LocalDateTime.now(),
                1,
                accountId,
                previousBalance,
                newBalance,
                transactionId
        );
    }
}