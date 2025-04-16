package net.skydiverlabs.cruiser.inventory.domain;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;

/**
 * @author Nico_ND1
 */
public interface Inventory extends Identifiable {
    int maxSize();

    @NotNull Collection<InventorySlot> slots();

    default @NotNull Optional<InventorySlot> slot(int index) {
        return slots().stream()
            .filter(s -> s.index() == index)
            .findFirst();
    }
}
