package net.skydiverlabs.cruiser.mirror.service;

import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface MirrorPingService {
    void ping(@NotNull UUID mirrorId, @NotNull List<Player> players);
}
