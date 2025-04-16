package net.skydiverlabs.cruiser.inventory.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public interface InventoryItem extends Identifiable {
    @NotNull String type(); // TODO: use Unity ServiceLocator(?)

    int amount();

    // TODO: custom data
}
