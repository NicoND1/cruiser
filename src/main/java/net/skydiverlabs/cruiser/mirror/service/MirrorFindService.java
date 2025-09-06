package net.skydiverlabs.cruiser.mirror.service;

import net.skydiverlabs.beater.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.controller.FindService;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface MirrorFindService extends FindService<Mirror> {
    @NotNull Optional<Mirror> find(@NotNull UUID id);

    @NotNull Optional<Mirror> findEmptyMirror();

    @NotNull Collection<Mirror> findAllMirrors();

    @NotNull Collection<Mirror> findAllActiveMirrors();
}
