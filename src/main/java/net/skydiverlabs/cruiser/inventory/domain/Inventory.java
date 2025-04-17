package net.skydiverlabs.cruiser.inventory.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;

/**
 * @author Nico_ND1
 */
public interface Inventory extends Identifiable {
    int getMaxSize();

    @NotNull Collection<InventorySlot> getSlots();

    default @NotNull Optional<InventorySlot> getSlot(int index) {
        return getSlots().stream()
            .filter(s -> s.getIndex() == index)
            .findFirst();
    }
}
