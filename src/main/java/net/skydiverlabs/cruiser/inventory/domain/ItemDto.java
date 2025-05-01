package net.skydiverlabs.cruiser.inventory.domain;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Serdeable
public class ItemDto implements Item{
    private UUID id;
    private String unityName;
    private String description;
    private int price;
    private int weight;
    private List<ItemStatDto> itemStats;

    public static @Nullable ItemDto ofNullable(@Nullable Item item) {
        if (item == null) {
            return null;
        }

        return new ItemDto(
                item.getId(),
                item.getUnityName(),
                item.getDescription(),
                item.getPrice(),
                item.getWeight(),
                item.getItemStats().stream().map(ItemStatDto::of).toList()
        );
    }

    public static @NotNull ItemDto of(@NotNull Item item) {
        return ofNullable(item);
    }
}
