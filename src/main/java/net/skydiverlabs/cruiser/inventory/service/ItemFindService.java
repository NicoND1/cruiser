package net.skydiverlabs.cruiser.inventory.service;

import net.skydiverlabs.cruiser.inventory.entity.ItemEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

public interface ItemFindService {
    @NotNull Optional<ItemEntity> find(@NotNull UUID id);

    @NotNull Optional<ItemEntity> findByUnityName(@NotNull String unityName);
}
