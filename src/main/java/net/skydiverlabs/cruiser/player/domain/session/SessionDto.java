package net.skydiverlabs.cruiser.player.domain.session;

import net.skydiverlabs.cruiser.mirror.domain.MirrorConnection;
import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public record SessionDto(
    @NotNull UUID id,
    @NotNull Player player,
    @NotNull MirrorConnection mirrorConnection,
    @NotNull String token,
    @NotNull State state
) implements Session {
}
