package net.skydiverlabs.cruiser.mirror.domain;

import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public interface MirrorConnection {
    @NotNull String getHost();

    int getPort();

    default boolean matches(@NotNull MirrorConnection other) {
        return this.getHost().equals(other.getHost()) && this.getPort() == other.getPort();
    }
}
