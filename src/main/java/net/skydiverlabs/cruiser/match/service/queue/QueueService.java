package net.skydiverlabs.cruiser.match.service.queue;

import net.skydiverlabs.beater.match.controller.SSEQueueEvent;
import net.skydiverlabs.beater.match.domain.queue.QueueEntry;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import reactor.core.publisher.Flux;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface QueueService {
    void add(@NotNull UUID playerId, @NotNull QueueEntry.Role role);

    void remove(@NotNull UUID playerId);

    @NotNull Flux<SSEQueueEvent<?>> playerEvents(@NotNull UUID playerId, @Nullable String lastId);
}
