package net.skydiverlabs.cruiser.match.service.sse;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.beater.match.controller.SSEQueueEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeoutException;

/**
 * @author Nico_ND1
 */
@Singleton
@Log4j2
public class SSEEventPublisherServiceImpl implements SSEEventPublisherService {
    private static final ExecutorService EXECUTOR_SERVICE = Executors.newSingleThreadExecutor();

    private final EventService eventService;
    private final Map<UUID, Sinks.Many<SSEQueueEvent<?>>> playerSinks = new ConcurrentHashMap<>();

    @Inject
    public SSEEventPublisherServiceImpl(EventService eventService) {
        this.eventService = eventService;
        eventService.subscribePubSub(this::handleMessaging);
    }

    @Override
    public <T> void publish(@NotNull UUID playerId, @NotNull SSEQueueEvent<T> event) {
        Sinks.Many<SSEQueueEvent<?>> sink = this.playerSinks.get(playerId);
        if (sink != null) {
            log.info("Publishing event to player {}: {}", playerId, event);
            Sinks.EmitResult emitResult = sink.tryEmitNext(event);
            log.info("Emit result for player {}: {}", playerId, emitResult);
        }

        this.eventService.addEvent(playerId, event, sink == null);
    }

    @Override
    public @NotNull Flux<SSEQueueEvent<?>> playerEvents(@NotNull UUID playerId, @Nullable String lastId) {
        Flux<SSEQueueEvent<?>> heartbeat = Flux.interval(Duration.ofSeconds(10))
            .map(i -> new SSEQueueEvent<>(SSEQueueEvent.Type.HEARTBEAT, null));

        if (this.playerSinks.containsKey(playerId)) {
            log.warn("Player {} already has an active SSE event stream", playerId);
        }

        Flux<SSEQueueEvent<?>> events = this.playerSinks.computeIfAbsent(playerId, id -> createSink()).asFlux().subscribeOn(Schedulers.fromExecutor(EXECUTOR_SERVICE)).doOnTerminate(() -> {
            log.warn("Removing player {} from SSE event streams.. or not?", playerId);
            this.playerSinks.remove(playerId);
        });

        Flux<SSEQueueEvent<?>> missedEvents = Flux.empty();
        if (lastId != null) {
            missedEvents = Flux.just(this.eventService.find(playerId, lastId).toArray(new SSEQueueEvent<?>[0]));
        }

        return Flux.merge(missedEvents, heartbeat, events)
            .timeout(Duration.ofSeconds(60))
            .onErrorStop()
            .doOnCancel(() -> {
                log.debug("Cancelling SSE event stream for player {}", playerId);
                this.playerSinks.remove(playerId);
            }).doFinally(signalType -> {
                log.debug("Finalizing SSE event stream for player {} with signal type: {}", playerId, signalType);
                this.playerSinks.remove(playerId);
            }).doOnTerminate(() -> {
                log.debug("Terminating SSE event stream for player {}", playerId);
                this.playerSinks.remove(playerId);
            }).doOnError(throwable -> {
                log.debug("Error in SSE event stream for player {}: {}", playerId, throwable.getMessage(), throwable);
            }).doOnError(TimeoutException.class, e -> {
                log.debug("Timeout in SSE event stream for player {}: {}", playerId, e.getMessage());
            });
    }

    @Override
    public void remove(@NotNull UUID playerId) {
        this.playerSinks.remove(playerId);
    }

    private @NotNull Sinks.Many<SSEQueueEvent<?>> createSink() {
        return Sinks.many().multicast().onBackpressureBuffer();
    }

    private void handleMessaging(@NotNull UUID playerId, @NotNull SSEQueueEvent<?> sseQueueEvent) {
        Sinks.Many<SSEQueueEvent<?>> playerSink = this.playerSinks.get(playerId);
        log.info("Handling messaging for player {}: {}", playerId, sseQueueEvent);
        if (playerSink != null) {
            log.info("Emitting event to player {}: {}", playerId, sseQueueEvent);
            playerSink.tryEmitNext(sseQueueEvent);
        }
    }
}
