package net.skydiverlabs.cruiser.match.service.sse;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.beater.match.controller.SSEQueueEvent;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
@Singleton
@Log4j2
public class SSEEventMapper {
    private final ObjectMapper objectMapper;

    @Inject
    public SSEEventMapper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public @NotNull <T> SSEQueueEvent<T> parse(@NotNull String rawEvent) {
        JavaType javaType = this.objectMapper.getTypeFactory().constructParametricType(SSEQueueEvent.class, Object.class);
        try {
            return this.objectMapper.readValue(rawEvent, javaType);
        } catch (JsonProcessingException e) {
            log.debug("Failed to parse SSEQueueEvent: {}", rawEvent, e);
            throw new RuntimeException("Error parsing event", e);
        }
    }

    public @NotNull String serialize(@NotNull SSEQueueEvent<?> event) {
        try {
            return this.objectMapper.writeValueAsString(event);
        } catch (JsonProcessingException e) {
            log.debug("Failed to serialize SSEQueueEvent: {}", event, e);
            throw new RuntimeException("Error serializing event", e);
        }
    }
}
