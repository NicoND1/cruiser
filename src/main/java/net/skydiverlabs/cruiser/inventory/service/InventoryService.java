package net.skydiverlabs.cruiser.inventory.service;

import net.skydiverlabs.cruiser.inventory.domain.InventoryItem;
import net.skydiverlabs.cruiser.inventory.domain.InventorySlot;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface InventoryService {
    @NotNull InventoryItem addItem(@NotNull UUID inventoryId, @NotNull String name, int amount);

    @NotNull InventoryItem removeItem(@NotNull UUID inventoryId, @NotNull String name);

    @NotNull InventoryItem setItemAmount(@NotNull UUID inventoryId, @NotNull String name, int amount);

    @NotNull InventorySlot equipItem(@NotNull UUID inventoryId, @NotNull String name, int slotIndex);

    @NotNull InventorySlot unequipItem(@NotNull UUID inventoryId, @NotNull String name);
}
