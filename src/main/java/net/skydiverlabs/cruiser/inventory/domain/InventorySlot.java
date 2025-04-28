package net.skydiverlabs.cruiser.inventory.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface InventorySlot extends Identifiable {
    int getIndex();

    @Nullable UUID getItemId();
}
