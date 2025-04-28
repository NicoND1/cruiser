package net.skydiverlabs.cruiser.inventory.domain;

import com.google.common.base.Preconditions;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventorySlotDto implements InventorySlot {
    private UUID id;
    private int index;
    private UUID itemId;

    public static @Nullable InventorySlotDto ofNullable(@Nullable InventorySlot slot) {
        if (slot == null) {
            return null;
        }

        return new InventorySlotDto(
            slot.getId(),
            slot.getIndex(),
            slot.getItemId()
        );
    }

    public static @NotNull InventorySlotDto of(@NotNull InventorySlot slot) {
        Preconditions.checkNotNull(slot);
        return ofNullable(slot);
    }
}
