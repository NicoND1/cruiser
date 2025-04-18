package net.skydiverlabs.cruiser.mirror.domain;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * @author Nico_ND1
 */
@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
@Serdeable
public class MirrorConnectionDto implements MirrorConnection {
    private String host;
    private int port;

    public static @Nullable MirrorConnectionDto ofNullable(@Nullable MirrorConnection connection) {
        if (connection == null) {
            return null;
        }

        return new MirrorConnectionDto(
            connection.getHost(),
            connection.getPort()
        );
    }

    public static @NotNull MirrorConnectionDto of(@NotNull MirrorConnection connection) {
        Preconditions.checkNotNull(connection);
        return ofNullable(connection);
    }
}
