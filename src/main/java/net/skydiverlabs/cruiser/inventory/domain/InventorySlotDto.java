package net.skydiverlabs.cruiser.inventory.domain;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public record InventorySlotDto(
    @NotNull UUID id,
    int index,
    @Nullable InventoryItem item
) implements InventorySlot {
}
