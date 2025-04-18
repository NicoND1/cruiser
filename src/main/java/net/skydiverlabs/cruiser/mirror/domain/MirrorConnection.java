package net.skydiverlabs.cruiser.mirror.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public interface MirrorConnection extends Identifiable {
    @NotNull String getHost();

    int getPort();

    default boolean matches(@NotNull MirrorConnection other) {
        return this.getHost().equals(other.getHost()) && this.getPort() == other.getPort();
    }
}
