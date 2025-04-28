package net.skydiverlabs.cruiser.inventory.service;

import net.skydiverlabs.cruiser.inventory.domain.InventoryItem;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface InventoryService {
    @NotNull InventoryItem addItem(@NotNull UUID inventoryId, @NotNull String type, int amount);

    void removeItem(@NotNull UUID inventoryId, @NotNull String type);

    void setItemAmount(@NotNull UUID inventoryId, @NotNull String type, int amount);

    void equipItem(@NotNull UUID inventoryId, @NotNull String type, int slotIndex);

    void unequipItem(@NotNull UUID inventoryId, @NotNull String type);
}
