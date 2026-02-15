package src.main.java.com.nimbusbank.shared.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.nimbusbank.shared.event.DomainEvent;

/**
 * Utility class for serializing and deserializing domain events.
 * */

public class EventSerializer {
    private static final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

    public static String serialize(DomainEvent event){
        try {
            return objectMapper.writeValueAsString(event);
        } catch (JsonProcessingException e){
            throw new RuntimeException("Failed to serialize event", e);
        }
    }

    public static <T extends DomainEvent> T deserialize(String json, Class<T> eventClass) {
        try {
            return objectMapper.readValue(json,eventClass);
        } catch (JsonProcessingException e){
            throw new RuntimeException("Failed to deserialize event", e);
        }
    }
}