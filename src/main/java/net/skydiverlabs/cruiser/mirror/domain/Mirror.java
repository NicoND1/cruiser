package net.skydiverlabs.cruiser.mirror.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Date;

/**
 * @author Nico_ND1
 */
public interface Mirror extends Identifiable, MirrorConnection {
    @NotNull Date lastUpdate();

    @NotNull Collection<net.skydiverlabs.cruiser.player.domain.Player> players();
}
