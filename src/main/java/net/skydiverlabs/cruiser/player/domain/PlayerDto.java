package net.skydiverlabs.cruiser.player.domain;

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
public class PlayerDto implements Player {
    private UUID id;
    private String name;

    public static @Nullable PlayerDto ofNullable(@Nullable Player player) {
        if (player == null) {
            return null;
        }

        return new PlayerDto(
            player.getId(),
            player.getName()
        );
    }

    public static @NotNull PlayerDto of(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        return ofNullable(player);
    }
}
