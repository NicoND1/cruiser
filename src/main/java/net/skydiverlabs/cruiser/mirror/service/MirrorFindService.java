package net.skydiverlabs.cruiser.mirror.service;

import net.skydiverlabs.cruiser.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;

/**
 * @author Nico_ND1
 */
public interface MirrorFindService {
    @NotNull Optional<Mirror> findJoinableMirror(@NotNull Player player);

    @NotNull Optional<Mirror> findMirror(@NotNull Player player);

    @NotNull Collection<Mirror> getMirrors();
}
