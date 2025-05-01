package net.skydiverlabs.cruiser.inventory.domain;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Serdeable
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

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public int getIndex() {
        return this.index;
    }

    @Override
    public @Nullable UUID getItemId() {
        return this.itemId;
    }
}
