package net.skydiverlabs.cruiser.mirror.service;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import net.skydiverlabs.beater.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.mirror.entity.MirrorEntity;
import net.skydiverlabs.cruiser.mirror.entity.MirrorRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;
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
    public @NotNull String getHeaderKey() {
        return "Mirror-Id";
    }

    @Override
    public @NotNull Optional<Mirror> find(@NotNull String rawKey) {
        UUID id;
        try {
            id = UUID.fromString(rawKey);
        } catch (IllegalArgumentException e) {
            throw new HttpStatusException(HttpStatus.NOT_ACCEPTABLE, "Invalid UUID format for resolvable key");
        }

        return find(id);
    }

    @Override
    public @NotNull Optional<Mirror> find(@NotNull UUID id) {
        return this.mirrorRepository.findById(id).map(Mirror.class::cast);
    }

    @Override
    public @NotNull Optional<Mirror> findEmptyMirror() {
        Collection<MirrorEntity> activeMirrors = this.mirrorRepository.findByActiveTrue();
        if (activeMirrors.isEmpty()) {
            return Optional.empty();
        }

        return activeMirrors.stream()
            .filter(mirrorEntity -> mirrorEntity.getPlayers().isEmpty())
            .map(Mirror.class::cast)
            .findFirst();
    }

    @Override
    public @NotNull Collection<Mirror> findAllMirrors() {
        return this.mirrorRepository.findAll().stream()
            .map(Mirror.class::cast)
            .toList();
    }

    @Override
    public @NotNull Collection<Mirror> findAllActiveMirrors() {
        return this.mirrorRepository.findByActiveTrue().stream()
            .map(Mirror.class::cast)
            .toList();
    }

    //@Scheduled
    public void testTimeout() {
        // TODO: timeout mirrors
    }
}
