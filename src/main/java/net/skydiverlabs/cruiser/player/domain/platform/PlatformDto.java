package net.skydiverlabs.cruiser.player.domain.platform;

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
public class PlatformDto implements Platform {
    private UUID id;
    private String name;

    public static @Nullable PlatformDto ofNullable(@Nullable Platform platform) {
        if (platform == null) {
            return null;
        }

        return new PlatformDto(
            platform.getId(),
            platform.getName()
        );
    }

    public static @NotNull PlatformDto of(@NotNull Platform platform) {
        Preconditions.checkNotNull(platform);
        return ofNullable(platform);
    }
}
