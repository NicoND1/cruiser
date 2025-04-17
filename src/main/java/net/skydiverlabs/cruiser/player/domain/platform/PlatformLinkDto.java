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
public class PlatformLinkDto implements PlatformLink {
    private UUID id;
    private PlatformDto platform;
    private String identifier;

    public static @Nullable PlatformLinkDto ofNullable(@Nullable PlatformLink link) {
        if (link == null) {
            return null;
        }

        return new PlatformLinkDto(
            link.getId(),
            PlatformDto.of(link.getPlatform()),
            link.getIdentifier()
        );
    }

    public static @NotNull PlatformLinkDto of(@NotNull PlatformLink link) {
        Preconditions.checkNotNull(link);
        return ofNullable(link);
    }
}
