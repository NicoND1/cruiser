package net.skydiverlabs.cruiser.player.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public interface Player extends Identifiable {
    @NotNull String getName();
}
