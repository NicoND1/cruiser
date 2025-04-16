package net.skydiverlabs.cruiser.inventory.domain;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public record InventoryDto(
    @NotNull UUID id,
    int maxSize,
    @NotNull Collection<InventorySlot> slots
    )implements Inventory {
}
