package net.skydiverlabs.cruiser.inventory.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

public interface Item extends Identifiable {
    @NotNull String getUnityName();

    @NotNull String getDescription();

    int getPrice();

    int getWeight();

    @NotNull Collection<ItemStat> getItemStats();
}
