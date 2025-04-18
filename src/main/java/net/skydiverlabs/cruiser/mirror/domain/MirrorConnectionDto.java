package net.skydiverlabs.cruiser.mirror.domain;

import com.google.common.base.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MirrorConnectionDto implements MirrorConnection {
    private UUID id; // TODO: remove
    private String host;
    private int port;

    public static @Nullable MirrorConnectionDto ofNullable(@Nullable MirrorConnection connection) {
        if (connection == null) {
            return null;
        }

        return new MirrorConnectionDto(
            connection.getId(),
            connection.getHost(),
            connection.getPort()
        );
    }

    public static @NotNull MirrorConnectionDto of(@NotNull MirrorConnection connection) {
        Preconditions.checkNotNull(connection);
        return ofNullable(connection);
    }
}
