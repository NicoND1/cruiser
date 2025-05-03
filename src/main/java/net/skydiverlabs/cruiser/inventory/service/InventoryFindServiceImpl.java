package net.skydiverlabs.cruiser.inventory.service;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.cruiser.inventory.entity.InventoryEntity;
import net.skydiverlabs.cruiser.inventory.entity.InventoryRepository;
import net.skydiverlabs.cruiser.inventory.entity.ItemEntity;
import net.skydiverlabs.cruiser.inventory.entity.ItemRepository;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import net.skydiverlabs.cruiser.player.service.PlayerFindService;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
public class InventoryFindServiceImpl implements InventoryFindService {
    private final InventoryRepository inventoryRepository;
    private final ItemRepository itemRepository;
    private final PlayerFindService playerFindService;

    @Inject
    public InventoryFindServiceImpl(InventoryRepository inventoryRepository, ItemRepository itemRepository, PlayerFindService playerFindService) {
        this.inventoryRepository = inventoryRepository;
        this.itemRepository = itemRepository;
        this.playerFindService = playerFindService;
    }

    @Override
    public @NotNull Optional<InventoryEntity> find(@NotNull UUID id) {
        return this.inventoryRepository.findById(id);
    }

    @Override
    public @NotNull Optional<InventoryEntity> findByPlayer(@NotNull UUID playerId) {
        return this.inventoryRepository.findByOwningPlayer_Id(playerId).or(() -> {
            PlayerEntity player = this.playerFindService.find(playerId).orElseThrow(EntityNotFoundException::new);

            InventoryEntity inventory = new InventoryEntity();
            inventory.setItems(new ArrayList<>());
            inventory.setSlots(new ArrayList<>());
            inventory.setOwningPlayer(player);

            this.inventoryRepository.save(inventory);
            return Optional.of(inventory);
        });
    }

    @Override
    public @NotNull List<ItemEntity> getAllItems() {
        return this.itemRepository.findAll();
    }
}
