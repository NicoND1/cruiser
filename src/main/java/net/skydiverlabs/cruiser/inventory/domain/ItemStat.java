package net.skydiverlabs.cruiser.inventory.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

public interface ItemStat extends Identifiable {
    @NotNull String getName();

    @NotNull String getValue();
}
