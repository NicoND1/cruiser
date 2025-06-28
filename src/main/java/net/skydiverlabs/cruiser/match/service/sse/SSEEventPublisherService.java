package net.skydiverlabs.cruiser.match.service.sse;

import net.skydiverlabs.beater.match.controller.SSEQueueEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import reactor.core.publisher.Flux;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface SSEEventPublisherService {
    <T> void publish(@NotNull UUID playerId, @NotNull SSEQueueEvent<T> event);

    @NotNull Flux<SSEQueueEvent<?>> playerEvents(@NotNull UUID playerId, @Nullable String lastId);

    void remove(@NotNull UUID playerId);
}
