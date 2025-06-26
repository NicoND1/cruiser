package net.skydiverlabs.cruiser.match.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.sse.Event;
import io.micronaut.security.annotation.Secured;
import io.micronaut.security.authentication.Authentication;
import io.micronaut.security.authentication.AuthorizationException;
import jakarta.inject.Inject;
import net.skydiverlabs.beater.match.controller.QueueControllerV1;
import net.skydiverlabs.beater.match.domain.queue.QueueEntry;
import net.skydiverlabs.cruiser.match.service.queue.QueueService;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Publisher;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Controller("/match/queue")
public class QueueControllerV1Impl implements QueueControllerV1 {
    private final QueueService queueService;
    private final ObjectMapper objectMapper;

    @Inject
    public QueueControllerV1Impl(QueueService queueService, ObjectMapper objectMapper) {
        this.queueService = queueService;
        this.objectMapper = objectMapper;
    }

    @Override
    @Secured("PLAYER")
    public Publisher<Event<?>> join(@Nullable String lastID, String queueType, Authentication authentication) {
        if (!authentication.getRoles().contains("PLAYER")) {
            throw new AuthorizationException(null);
        }

        UUID playerId = UUID.fromString(authentication.getName());
        this.queueService.add(playerId, QueueEntry.Role.valueOf(queueType));
        return this.queueService.playerEvents(playerId, lastID)
            .doOnTerminate(() -> {
                this.queueService.remove(playerId);
            }).doOnCancel(() -> {
                this.queueService.remove(playerId);
            }).map(sseQueueEvent -> {
                if (sseQueueEvent.getData() != null) {
                    try {
                        String value = this.objectMapper.writeValueAsString(sseQueueEvent.getData());
                        return Event.of(value).id(sseQueueEvent.getId()).name(sseQueueEvent.getType().name());
                    } catch (JsonProcessingException e) {
                        throw new RuntimeException(e);
                    }
                }
                return Event.of("/").id(sseQueueEvent.getId()).name(sseQueueEvent.getType().name());
            });
    }
}
