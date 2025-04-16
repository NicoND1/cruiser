package net.skydiverlabs.cruiser.player.domain.platform;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public record PlatformLinkDto(
    @NotNull UUID id,
    @NotNull Platform platform,
    @NotNull String identifier
) implements PlatformLink {
}
