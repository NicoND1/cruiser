package net.skydiverlabs.cruiser.player.service;

import net.skydiverlabs.cruiser.player.domain.platform.PlatformLink;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface PlayerService {
    @NotNull PlatformLink addPlatformLink(
        @NotNull UUID id,
        @NotNull String platformName,
        @NotNull String identifier
    );

    void removePlatformLink(
        @NotNull UUID id,
        @NotNull String platformName
    );
}
