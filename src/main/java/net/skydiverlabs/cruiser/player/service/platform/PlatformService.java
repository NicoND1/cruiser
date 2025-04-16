package net.skydiverlabs.cruiser.player.service.platform;

import net.skydiverlabs.cruiser.player.domain.platform.Platform;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * @author Nico_ND1
 */
public interface PlatformService {
    @NotNull Optional<Platform> find(@NotNull String name);
}
