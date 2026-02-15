package com.nimbusbank.shared.outbox;

import java.time.LocalDateTime;
import java.util.UUID;
import com.nimbusbank.shared.outbox.OutboxStatus;

public class OutboxEvent {
    private UUID id;
    private UUID aggregateId;
    private String eventType;
    private String payload;
    private OutboxStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime publishedAt;
    private int retryCount;

    public OutboxEvent(){
    }

    public OutboxEvent(UUID aggregateId, String eventType, String payload){
        this.id = UUID.randomUUID();
        this.aggregateId = aggregateId;
        this.eventType = eventType;
        this.payload = payload;
        this.status = OutboxStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.retryCount = 0;
    }

    public UUID getId(){
        return id;
    }

    public void setId(UUID id){
        this.id = id;
    }

    public UUID getAggregateId(){
        return  aggregateId;
    }

    public void setAggregateId(UUID aggregateId){
        this.aggregateId = aggregateId;
    }

    public String getEventType(){
        return eventType;
    }

    public void setEventType(String eventType){
        this.eventType = eventType;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload){
        this.payload = payload;
    }

    public OutboxStatus getStatus(){
        return status;
    }

    public void setStatus(OutboxStatus status){
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }

    public LocalDateTime getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(LocalDateTime publishedAt){
        this.publishedAt = publishedAt;
    }

    public int getRetryCount(){
        return retryCount;
    }

    public void setRetryCount(int retryCount){
        this.retryCount = retryCount;
    }

    public void markAsPublished(){
        this.status = OutboxStatus.PUBLISHED;
        this.publishedAt = LocalDateTime.now();
    }

    public void incrementRetryCount(){
        this.retryCount++;
    }
}