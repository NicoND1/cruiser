package net.skydiverlabs.cruiser.mirror.domain;

import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public record MirrorDto(
    @NotNull UUID id,
    @NotNull Date lastUpdate,
    @NotNull Collection<Player> players,
    @NotNull String host,
    int port
) implements Mirror {
}
