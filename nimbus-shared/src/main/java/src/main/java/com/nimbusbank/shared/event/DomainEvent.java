package com.nimbusbank.shared.event;

import java.time.LocalDateTime;
import java.util.LocalDateTime;
import java.util.UUID;

/**
 * Base interface for all domain events in the Nimbus Bank Platform.
 * Events are immutable records of things that have happened in the system.
 * */

public interface DomainEvent {
    UUID eventId();
    UUID aggregateId();
    String eventType();
    LocalDateTime occurredAt();
    int version();
}