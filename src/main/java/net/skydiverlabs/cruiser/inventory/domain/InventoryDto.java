package net.skydiverlabs.cruiser.inventory.domain;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Serdeable
public class InventoryDto implements Inventory {
    private UUID id;
    private Collection<InventoryItemDto> items;
    private Collection<InventorySlotDto> slots;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull Collection<InventoryItem> getItems() {
        return this.items.stream()
            .map(InventoryItem.class::cast)
            .toList();
    }

    @Override
    public @NotNull Collection<InventorySlot> getSlots() {
        return this.slots.stream()
            .map(InventorySlot.class::cast)
            .toList();
    }

    public static @Nullable InventoryDto ofNullable(@Nullable Inventory inventory) {
        if (inventory == null) {
            return null;
        }

        return new InventoryDto(
            inventory.getId(),
            inventory.getItems().stream()
                .map(InventoryItemDto::of)
                .toList(),
            inventory.getSlots().stream()
                .map(InventorySlotDto::of)
                .toList()
        );
    }

    public static @NotNull InventoryDto of(@NotNull Inventory inventory) {
        return ofNullable(inventory);
    }
}
