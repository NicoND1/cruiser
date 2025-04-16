package net.skydiverlabs.cruiser.mirror.domain.object;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public record PersistedObjectDto(
    @NotNull UUID id,
    @NotNull String type,
    @NotNull Transform transform
) implements PersistedObject {
}
