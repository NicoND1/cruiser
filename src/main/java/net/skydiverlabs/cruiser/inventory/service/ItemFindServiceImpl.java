package net.skydiverlabs.cruiser.inventory.service;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import net.skydiverlabs.cruiser.inventory.entity.ItemEntity;
import net.skydiverlabs.cruiser.inventory.entity.ItemRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

@Singleton
public class ItemFindServiceImpl implements ItemFindService {
    private final ItemRepository itemRepository;

    @Inject
    public ItemFindServiceImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public @NotNull Optional<ItemEntity> find(@NotNull UUID id) {
        return this.itemRepository.findById(id);
    }

    @Override
    public @NotNull Optional<ItemEntity> findByUnityName(@NotNull String unityName) {
        return this.itemRepository.findItemByUnityName(unityName);
    }
}
