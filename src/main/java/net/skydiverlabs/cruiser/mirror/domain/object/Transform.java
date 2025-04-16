package net.skydiverlabs.cruiser.mirror.domain.object;

import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public record Transform(
    @NotNull Vector3D position,
    @NotNull Quaternion rotation,
    @NotNull Vector3D scale
) {
}
