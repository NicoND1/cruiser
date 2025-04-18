package net.skydiverlabs.cruiser.mirror.service;

import io.micronaut.scheduling.annotation.Scheduled;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import net.skydiverlabs.cruiser.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.mirror.entity.MirrorRepository;
import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
public class MirrorFindServiceV1 implements MirrorFindService {
    private final MirrorRepository mirrorRepository;

    @Inject
    public MirrorFindServiceV1(MirrorRepository mirrorRepository) {
        this.mirrorRepository = mirrorRepository;
    }

    @Override
    public @NotNull Optional<Mirror> find(@NotNull UUID id) {
        return this.mirrorRepository.findById(id).map(Mirror.class::cast);
    }

    @Override
    public @NotNull Optional<Mirror> findJoinableMirror(@NotNull Player player) {
        return Optional.empty();
    }

    @Override
    public @NotNull Collection<Mirror> getMirrors() {
        return this.mirrorRepository.findAll().stream()
            .map(Mirror.class::cast)
            .toList();
    }

    @Scheduled
    public void testTimeout() {
        // TODO: timeout mirrors
    }
}
