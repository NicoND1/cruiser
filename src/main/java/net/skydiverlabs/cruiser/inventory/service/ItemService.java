package net.skydiverlabs.cruiser.inventory.service;

import net.skydiverlabs.cruiser.inventory.domain.Item;
import net.skydiverlabs.cruiser.inventory.domain.ItemStat;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.UUID;

public interface ItemService {
    @NotNull Item addItem(@NotNull String unityName, @NotNull String description, int price, int weight, Collection<ItemStat> itemStats);

    @NotNull Item removeItem(@NotNull String unityName);
}
