package net.skydiverlabs.cruiser.inventory.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.Nullable;

/**
 * @author Nico_ND1
 */
public interface InventorySlot extends Identifiable {
    int getIndex();

    @Nullable InventoryItem getItem();
}
