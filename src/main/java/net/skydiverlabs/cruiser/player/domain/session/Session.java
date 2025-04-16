package net.skydiverlabs.cruiser.player.domain.session;

import net.skydiverlabs.cruiser.domain.Identifiable;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnection;
import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public interface Session extends Identifiable {
    @NotNull Player player();

    @NotNull MirrorConnection mirrorConnection();

    @NotNull String token();

    @NotNull State state();

    enum State {
        INITIATED,
        CONNECTING,
        CONNECTED,
        DISCONNECTED,
        DESTROYED
    }
}
