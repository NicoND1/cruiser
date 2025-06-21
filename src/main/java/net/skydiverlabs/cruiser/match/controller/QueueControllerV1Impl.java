package net.skydiverlabs.cruiser.match.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.sse.Event;
import io.micronaut.security.authentication.Authentication;
import io.micronaut.security.authentication.AuthorizationException;
import jakarta.inject.Inject;
import net.skydiverlabs.beater.match.controller.QueueControllerV1;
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

    @Inject
    public QueueControllerV1Impl(QueueService queueService) {
        this.queueService = queueService;
    }

    @Override
    public Publisher<Event<?>> join(@Nullable String lastID, String queueType, Authentication authentication) {
        if (!authentication.getRoles().contains("PLAYER")) {
            throw new AuthorizationException(null);
        }

        UUID playerId = UUID.fromString(authentication.getName());
        return this.queueService.playerEvents(playerId, lastID)
            .doOnTerminate(() -> {
                this.queueService.remove(playerId);
            }).doOnCancel(() -> {
                this.queueService.remove(playerId);
            }).map(sseQueueEvent -> {
                return Event.of(sseQueueEvent.getData()).id(sseQueueEvent.getId()).name(sseQueueEvent.getType().name());
            });
    }
}
