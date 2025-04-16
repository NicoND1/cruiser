package net.skydiverlabs.cruiser.player.domain.platform;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public record PlatformDto(
    @NotNull UUID id,
    @NotNull String name
) implements Platform {
}
