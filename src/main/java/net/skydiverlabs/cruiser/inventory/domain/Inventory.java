package net.skydiverlabs.cruiser.inventory.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

/**
 * @author Nico_ND1
 */
public interface Inventory extends Identifiable {
    @NotNull Collection<InventoryItem> getItems();

    @NotNull Collection<InventorySlot> getSlots();
}
