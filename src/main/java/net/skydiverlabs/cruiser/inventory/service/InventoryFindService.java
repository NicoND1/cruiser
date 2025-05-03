package net.skydiverlabs.cruiser.inventory.service;

import net.skydiverlabs.cruiser.inventory.entity.InventoryEntity;
import net.skydiverlabs.cruiser.inventory.entity.ItemEntity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface InventoryFindService {
    @NotNull Optional<InventoryEntity> find(@NotNull UUID id);

    @NotNull Optional<InventoryEntity> findByPlayer(@NotNull UUID playerId);

    @NotNull List<ItemEntity> getAllItems();
}
