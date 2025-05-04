package net.skydiverlabs.cruiser.inventory.service;

import net.skydiverlabs.beater.inventory.domain.Item;
import net.skydiverlabs.beater.inventory.domain.ItemStat;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

public interface ItemService {
    @NotNull Item addItem(@NotNull String unityName, @NotNull String name, @NotNull String description, @NotNull Collection<ItemStat> itemStats);

    @NotNull Item removeItem(@NotNull String unityName);

    @NotNull Item setImageData(@NotNull String unityName, byte[] imageData);
}
