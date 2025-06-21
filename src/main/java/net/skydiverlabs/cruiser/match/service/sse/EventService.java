package net.skydiverlabs.cruiser.match.service.sse;

import net.skydiverlabs.beater.match.controller.SSEQueueEvent;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;

/**
 * @author Nico_ND1
 */
public interface EventService {
    <T> void addEvent(@NotNull UUID playerId, @NotNull SSEQueueEvent<T> event, boolean sendPubSub);

    List<SSEQueueEvent<Object>> find(@NotNull UUID playerId, @NotNull String lastId);

    void subscribePubSub(@NotNull BiConsumer<UUID, SSEQueueEvent<?>> pubSubConsumer);
}
