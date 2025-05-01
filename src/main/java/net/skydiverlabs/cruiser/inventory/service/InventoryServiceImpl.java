package net.skydiverlabs.cruiser.inventory.service;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import io.micronaut.transaction.annotation.Transactional;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.cruiser.inventory.domain.InventoryItem;
import net.skydiverlabs.cruiser.inventory.domain.InventorySlot;
import net.skydiverlabs.cruiser.inventory.entity.InventoryEntity;
import net.skydiverlabs.cruiser.inventory.entity.InventoryItemEntity;
import net.skydiverlabs.cruiser.inventory.entity.InventoryRepository;
import net.skydiverlabs.cruiser.inventory.entity.InventorySlotEntity;
import net.skydiverlabs.cruiser.inventory.entity.ItemEntity;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/**
 * @author Nico_ND1
 */
@Singleton
public class InventoryServiceImpl implements InventoryService {
    private final InventoryFindService findService;
    private final InventoryRepository repository;
    private final ItemFindService itemFindService;

    @Inject
    public InventoryServiceImpl(InventoryFindService findService, InventoryRepository repository, ItemFindService itemFindService) {
        this.findService = findService;
        this.repository = repository;
        this.itemFindService = itemFindService;
    }

    @Override
    @Transactional
    public @NotNull InventoryItem addItem(@NotNull UUID inventoryId, @NotNull String name, int amount) {
        InventoryEntity inventory = this.findService.find(inventoryId).orElseThrow(EntityNotFoundException::new);

        return inventory.findItem(name)
            .map(item -> {
                item.setAmount(item.getAmount() + amount);
                this.repository.save(inventory);
                return item;
            }).orElseGet(() -> {
                ItemEntity item = this.itemFindService.findByUnityName(name).orElseThrow(EntityNotFoundException::new);
                InventoryItemEntity inventoryItem = inventory.addItem(item, amount);
                this.repository.save(inventory);
                return inventoryItem;
            });
    }

    @Override
    @Transactional
    public @NotNull InventoryItem removeItem(@NotNull UUID inventoryId, @NotNull String name) {
        InventoryEntity inventory = this.findService.find(inventoryId).orElseThrow(EntityNotFoundException::new);
        var optItem = inventory.findItem(name);
        if (optItem.isEmpty()) {
            throw new HttpStatusException(HttpStatus.PRECONDITION_FAILED, "Item for type " + name + " not found");
        }

        InventoryItemEntity item = optItem.get();
        inventory.getItemEntities().remove(item);
        this.repository.save(inventory);
        return item;
    }

    @Override
    @Transactional
    public @NotNull InventoryItem setItemAmount(@NotNull UUID inventoryId, @NotNull String name, int amount) {
        InventoryEntity inventory = this.findService.find(inventoryId).orElseThrow(EntityNotFoundException::new);
        return inventory.findItem(name).map(item -> {
            item.setAmount(amount);
            this.repository.save(inventory);
            return item;
        }).orElseThrow(() -> new HttpStatusException(HttpStatus.PRECONDITION_FAILED, "Item for type " + name + " not found"));
    }

    @Override
    @Transactional
    public @NotNull InventorySlot equipItem(@NotNull UUID inventoryId, @NotNull String name, int slotIndex) {
        InventoryEntity inventory = this.findService.find(inventoryId).orElseThrow(EntityNotFoundException::new);
        InventoryItemEntity item = inventory.findItem(name).orElseThrow(EntityNotFoundException::new);

        AtomicReference<InventorySlot> result = new AtomicReference<>();
        inventory.findSlot(slotIndex).ifPresentOrElse(slot -> {
            slot.setItem(item);
            result.set(slot);
        }, () -> {
            InventorySlotEntity slot = new InventorySlotEntity();
            slot.setIndex(slotIndex);
            slot.setItem(item);
            inventory.getSlotEntities().add(slot);
            result.set(slot);
        });

        this.repository.save(inventory);
        return result.get();
    }

    @Override
    @Transactional
    public @NotNull InventorySlot unequipItem(@NotNull UUID inventoryId, @NotNull String name) {
        InventoryEntity inventory = this.findService.find(inventoryId).orElseThrow(EntityNotFoundException::new);
        InventoryItemEntity item = inventory.findItem(name).orElseThrow(EntityNotFoundException::new);

        var optSlot = inventory.getSlotEntities().stream().filter(slot -> item.getId().equals(slot.getItemId())).findFirst();
        if (optSlot.isEmpty()) {
            throw new HttpStatusException(HttpStatus.PRECONDITION_REQUIRED, "sync error"); // TODO: better handling/recovery for sync errors
        }

        inventory.getSlotEntities().remove(optSlot.get());
        this.repository.save(inventory);
        return optSlot.get();
    }
}
