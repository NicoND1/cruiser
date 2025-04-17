package net.skydiverlabs.cruiser.player.domain.platform;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public interface Platform extends Identifiable {
    @NotNull String getName();
}
