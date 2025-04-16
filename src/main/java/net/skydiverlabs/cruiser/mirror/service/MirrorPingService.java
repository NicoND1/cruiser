package net.skydiverlabs.cruiser.mirror.service;

import net.skydiverlabs.cruiser.mirror.domain.MirrorConnection;
import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * @author Nico_ND1
 */
public interface MirrorPingService {
    void ping(@NotNull MirrorConnection connection, @NotNull List<Player> players);
}
