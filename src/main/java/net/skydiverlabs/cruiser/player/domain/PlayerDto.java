package net.skydiverlabs.cruiser.player.domain;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public record PlayerDto(
    @NotNull UUID id,
    @NotNull String name
) implements Player {
}
