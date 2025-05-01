package net.skydiverlabs.cruiser.inventory.domain;

import io.micronaut.serde.annotation.Serdeable;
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
@Serdeable
public class InventoryItemDto implements InventoryItem {
    private UUID id;
    private ItemDto item;
    private int amount;

    public static @Nullable InventoryItemDto ofNullable(@Nullable InventoryItem item) {
        if (item == null) {
            return null;
        }

        return new InventoryItemDto(
            item.getId(),
            ItemDto.of(item.getItem()),
            item.getAmount()
        );
    }

    public static @NotNull InventoryItemDto of(@NotNull InventoryItem item) {
        return ofNullable(item);
    }
}
