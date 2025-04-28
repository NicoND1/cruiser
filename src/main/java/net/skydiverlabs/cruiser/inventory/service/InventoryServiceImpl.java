package net.skydiverlabs.cruiser.inventory.service;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import io.micronaut.transaction.annotation.Transactional;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.cruiser.inventory.domain.InventoryItem;
import net.skydiverlabs.cruiser.inventory.entity.InventoryEntity;
import net.skydiverlabs.cruiser.inventory.entity.InventoryItemEntity;
import net.skydiverlabs.cruiser.inventory.entity.InventoryRepository;
import net.skydiverlabs.cruiser.inventory.entity.InventorySlotEntity;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
public class InventoryServiceImpl implements InventoryService {
    private final InventoryFindService findService;
    private final InventoryRepository repository;

    @Inject
    public InventoryServiceImpl(InventoryFindService findService, InventoryRepository repository) {
        this.findService = findService;
        this.repository = repository;
    }

    @Override
    @Transactional
    public @NotNull InventoryItem addItem(@NotNull UUID inventoryId, @NotNull String type, int amount) {
        InventoryEntity inventory = this.findService.find(inventoryId).orElseThrow(EntityNotFoundException::new);

        return inventory.findItem(type)
            .map(item -> {
                item.setAmount(item.getAmount() + amount);
                this.repository.save(inventory);
                return item;
            }).orElseGet(() -> {
                InventoryItemEntity item = inventory.addItem(type, amount);
                this.repository.save(inventory);
                return item;
            });
    }

    @Override
    @Transactional
    public void removeItem(@NotNull UUID inventoryId, @NotNull String type) {
        InventoryEntity inventory = this.findService.find(inventoryId).orElseThrow(EntityNotFoundException::new);
        inventory.findItem(type).ifPresentOrElse(item -> {
            inventory.getItemEntities().remove(item);
            this.repository.save(inventory);
        }, () -> {
            throw new HttpStatusException(HttpStatus.PRECONDITION_FAILED, "Item for type " + type + " not found");
        });
    }

    @Override
    @Transactional
    public void setItemAmount(@NotNull UUID inventoryId, @NotNull String type, int amount) {
        InventoryEntity inventory = this.findService.find(inventoryId).orElseThrow(EntityNotFoundException::new);
        inventory.findItem(type).ifPresentOrElse(item -> {
            item.setAmount(amount);
            this.repository.save(inventory);
        }, () -> {
            throw new HttpStatusException(HttpStatus.PRECONDITION_FAILED, "Item for type " + type + " not found");
        });
    }

    @Override
    @Transactional
    public void equipItem(@NotNull UUID inventoryId, @NotNull String type, int slotIndex) {
        InventoryEntity inventory = this.findService.find(inventoryId).orElseThrow(EntityNotFoundException::new);
        InventoryItemEntity item = inventory.findItem(type).orElseThrow(EntityNotFoundException::new);

        inventory.findSlot(slotIndex).ifPresentOrElse(slot -> {
            slot.setItem(item);
        }, () -> {
            InventorySlotEntity slot = new InventorySlotEntity();
            slot.setIndex(slotIndex);
            slot.setItem(item);
            inventory.getSlotEntities().add(slot);
        });

        this.repository.save(inventory);
    }

    @Override
    @Transactional
    public void unequipItem(@NotNull UUID inventoryId, @NotNull String type) {
        InventoryEntity inventory = this.findService.find(inventoryId).orElseThrow(EntityNotFoundException::new);
        InventoryItemEntity item = inventory.findItem(type).orElseThrow(EntityNotFoundException::new);

        var optSlot = inventory.getSlotEntities().stream().filter(slot -> item.getId().equals(slot.getItemId())).findFirst();
        if (optSlot.isEmpty()) {
            throw new HttpStatusException(HttpStatus.PRECONDITION_REQUIRED, "sync error"); // TODO: better handling/recovery for sync errors
        }

        inventory.getSlotEntities().remove(optSlot.get());
        this.repository.save(inventory);
    }
}
