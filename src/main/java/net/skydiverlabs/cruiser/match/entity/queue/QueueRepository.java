package net.skydiverlabs.cruiser.match.entity.queue;

import net.skydiverlabs.beater.match.domain.queue.QueueEntry;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface QueueRepository {
    boolean contains(@NotNull UUID playerId);

    void add(@NotNull UUID playerId, @NotNull QueueEntry.Role role);

    void remove(@NotNull UUID playerId);
}
