package net.skydiverlabs.cruiser.player.service;

import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface PlayerFindService {
    @NotNull Optional<PlayerEntity> find(@NotNull UUID id);

    @NotNull Optional<PlayerEntity> find(@NotNull String name);
}
