package net.skydiverlabs.cruiser.match.service.queue;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import net.skydiverlabs.beater.match.controller.SSEQueueEvent;
import net.skydiverlabs.beater.match.domain.queue.QueueEntry;
import net.skydiverlabs.cruiser.match.entity.queue.QueueRepository;
import net.skydiverlabs.cruiser.match.service.sse.SSEEventPublisherService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import reactor.core.publisher.Flux;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
public class QueueServiceImpl implements QueueService {
    private final QueueRepository queueRepository;
    private final SSEEventPublisherService publisherService;

    @Inject
    public QueueServiceImpl(QueueRepository queueRepository, SSEEventPublisherService publisherService) {
        this.queueRepository = queueRepository;
        this.publisherService = publisherService;
    }

    @Override
    public void add(@NotNull UUID playerId, @NotNull QueueEntry.Role role) {
        if (this.queueRepository.contains(playerId)) {
            remove(playerId);
        }

        this.queueRepository.add(playerId, role);
    }

    @Override
    public void remove(@NotNull UUID playerId) {
        this.queueRepository.remove(playerId);
        this.publisherService.remove(playerId);
    }

    @Override
    public @NotNull Flux<SSEQueueEvent<?>> playerEvents(@NotNull UUID playerId, @Nullable String lastId) {
        return this.publisherService.playerEvents(playerId, lastId);
    }
}
