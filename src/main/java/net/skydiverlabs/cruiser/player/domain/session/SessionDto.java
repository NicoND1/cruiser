package net.skydiverlabs.cruiser.player.domain.session;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnection;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnectionDto;
import net.skydiverlabs.cruiser.player.domain.Player;
import net.skydiverlabs.cruiser.player.domain.PlayerDto;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Session", description = "Session (DTO)")
@Serdeable
public class SessionDto implements Session {
    private UUID id;
    private PlayerDto player;
    private MirrorConnectionDto mirrorConnection;
    private String token;
    private State state;

    public static @Nullable SessionDto ofNullable(@Nullable Session session) {
        if (session == null) {
            return null;
        }

        return new SessionDto(
            session.getId(),
            PlayerDto.ofNullable(session.getPlayer()),
            MirrorConnectionDto.ofNullable(session.getMirrorConnection()),
            session.getToken(),
            session.getState()
        );
    }

    public static @NotNull SessionDto of(@NotNull Session session) {
        Preconditions.checkNotNull(session);
        return ofNullable(session);
    }

    @Override
    @Schema(description = "ID of the entity")
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    @Schema(description = "Associated player")
    public @NotNull Player getPlayer() {
        return this.player;
    }

    @Override
    @Schema(description = "Mirror connection details")
    public @NotNull MirrorConnection getMirrorConnection() {
        return this.mirrorConnection;
    }

    @Override
    @Schema(description = "Token used for further authentication")
    public @NotNull String getToken() {
        return this.token;
    }

    @Override
    @Schema(description = "Current state")
    public @NotNull State getState() {
        return this.state;
    }
}
