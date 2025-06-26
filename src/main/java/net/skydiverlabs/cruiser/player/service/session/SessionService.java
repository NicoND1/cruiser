package net.skydiverlabs.cruiser.player.service.session;

import net.skydiverlabs.beater.mirror.domain.MirrorConnection;
import net.skydiverlabs.beater.player.domain.Player;
import net.skydiverlabs.cruiser.player.domain.session.Session;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface SessionService {
    @NotNull Session createSession(@NotNull Player player, @NotNull MirrorConnection mirrorConnection);

    void pingSession(@NotNull String token);

    void disbandSession(@NotNull UUID sessionId, boolean disconnected);

    void confirmConnection(@NotNull UUID sessionId);
}
