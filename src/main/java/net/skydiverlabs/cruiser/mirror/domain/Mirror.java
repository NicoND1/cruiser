package net.skydiverlabs.cruiser.mirror.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Date;

/**
 * @author Nico_ND1
 */
public interface Mirror extends Identifiable, MirrorConnection {
    @NotNull Date getLastUpdate();

    @NotNull Collection<Player> getPlayers();
}
