package net.skydiverlabs.cruiser.inventory.domain;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public record InventoryItemDto(
    @NotNull UUID id,
    @NotNull String type,
    int amount
) implements InventoryItem {
}
