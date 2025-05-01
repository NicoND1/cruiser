package net.skydiverlabs.cruiser.inventory.domain;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Serdeable
public class ItemStatDto implements ItemStat{
    private UUID id;
    private String name;
    private String value;

    public static @Nullable ItemStatDto ofNullable(@Nullable ItemStat itemStat) {
        if (itemStat == null) {
            return null;
        }

        return new ItemStatDto(
                itemStat.getId(),
                itemStat.getName(),
                itemStat.getValue()
        );
    }

    public static @NotNull ItemStatDto of(@NotNull ItemStat itemStat) {
        return ofNullable(itemStat);
    }
}
