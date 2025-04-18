package net.skydiverlabs.cruiser.player.domain;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(name = "Player", description = "Player (DTO)")
@Serdeable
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

    @Override
    @Schema(description = "ID of the entity")
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    @Schema(description = "Name")
    public @NotNull String getName() {
        return this.name;
    }
}
