package net.skydiverlabs.cruiser.player.service.session;

import net.skydiverlabs.cruiser.player.domain.Player;
import net.skydiverlabs.cruiser.player.domain.session.Session;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public interface SessionService {
    @NotNull Session createSession(@NotNull Player player);

    void disbandSession(@NotNull Player player, boolean disconnected);

    void confirmConnection(@NotNull Player player);
}
