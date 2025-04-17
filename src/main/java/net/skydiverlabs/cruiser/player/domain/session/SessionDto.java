package net.skydiverlabs.cruiser.player.domain.session;

import com.google.common.base.Preconditions;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnectionDto;
import net.skydiverlabs.cruiser.player.domain.PlayerDto;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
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
}
