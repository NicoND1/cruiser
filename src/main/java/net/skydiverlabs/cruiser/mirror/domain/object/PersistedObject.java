package net.skydiverlabs.cruiser.mirror.domain.object;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public interface PersistedObject extends Identifiable {
    @NotNull String getType();

    @NotNull Transform getTransform();

    // TODO: custom data
}
