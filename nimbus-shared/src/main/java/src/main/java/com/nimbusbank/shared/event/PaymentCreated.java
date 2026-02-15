package com.nimbusbank.shared.event;

import java.util.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PaymentCreated(
    UUID eventId,
    UUID aggregateId,
    String eventType,
    LocalDateTime occurredAt,
    int version,
    UUID paymentId,
    UUID fromAccountId,
    UUID toAccountId,
    BigDecimal amount,
    String currency,
    String paymentType
) implements DomainEvent {
    public PaymentCreated(UUID paymentId, UUID fromAccountId, UUID toAccountId, BigDecimal amount, String currency, String paymentType){
        this(UUID.randomUUID(),
                paymentId,
                "PaymentCreated",
                LocalDateTime.now(),
                1,
                paymentId,
                fromAccountId,
                toAccountId,
                amount,
                currency,
                paymentType
        );
    }
}