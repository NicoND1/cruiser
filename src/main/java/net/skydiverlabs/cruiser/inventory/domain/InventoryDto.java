package net.skydiverlabs.cruiser.inventory.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryDto implements Inventory {
    private UUID id;
    private int maxSize;
    private Collection<InventorySlotDto> slots;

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
            inventory.getMaxSize(),
            inventory.getSlots().stream()
                .map(InventorySlotDto::of)
                .toList()
        );
    }

    public static @NotNull InventoryDto of(@NotNull Inventory inventory) {
        return ofNullable(inventory);
    }
}
