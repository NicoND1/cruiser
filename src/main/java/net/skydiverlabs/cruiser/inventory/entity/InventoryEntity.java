package net.skydiverlabs.cruiser.inventory.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.skydiverlabs.cruiser.inventory.domain.Inventory;
import net.skydiverlabs.cruiser.inventory.domain.InventoryItem;
import net.skydiverlabs.cruiser.inventory.domain.InventorySlot;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table
@Setter
@NoArgsConstructor
public class InventoryEntity implements Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToMany(orphanRemoval = true, fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<InventoryItemEntity> items;

    @OneToMany(orphanRemoval = true, fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<InventorySlotEntity> slots;

    @OneToOne(orphanRemoval = true, fetch = FetchType.LAZY)
    private PlayerEntity owningPlayer;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull Collection<InventoryItem> getItems() {
        return this.items.stream().map(InventoryItem.class::cast).toList();
    }

    public @NotNull Collection<InventoryItemEntity> getItemEntities() {
        return this.items;
    }

    public @NotNull InventoryItemEntity addItem(@NotNull ItemEntity item, int amount) {
        for (InventoryItemEntity inventoryItem : this.items) {
            if (inventoryItem.getItem().getId().equals(item.getId())) {
                inventoryItem.setAmount(inventoryItem.getAmount() + amount);
                return inventoryItem;
            }
        }

        InventoryItemEntity inventoryItem = new InventoryItemEntity();
        inventoryItem.setItem(item);
        inventoryItem.setAmount(amount);
        this.items.add(inventoryItem);
        return inventoryItem;
    }

    public @NotNull Optional<InventoryItemEntity> findItem(@NotNull String name) {
        return this.items.stream()
            .filter(item -> item.getItem().getUnityName().equals(name))
            .findFirst();
    }

    public @NotNull Optional<InventoryItemEntity> findItem(@NotNull UUID id) {
        return this.items.stream()
            .filter(item -> item.getId().equals(id))
            .findFirst();
    }

    @Override
    public @NotNull Collection<InventorySlot> getSlots() {
        return this.slots.stream().map(InventorySlot.class::cast).toList();
    }

    public @NotNull Collection<InventorySlotEntity> getSlotEntities() {
        return this.slots;
    }

    public @NotNull Optional<InventorySlotEntity> findSlot(int index) {
        return this.slots.stream()
            .filter(s -> s.getIndex() == index)
            .findFirst();
    }

    public PlayerEntity getOwningPlayer() {
        return owningPlayer;
    }
}
