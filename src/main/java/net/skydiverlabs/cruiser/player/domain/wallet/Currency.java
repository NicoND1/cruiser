package net.skydiverlabs.cruiser.player.domain.wallet;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

public interface Currency extends Identifiable {
    @NotNull String getName();

    long getAmount();
}