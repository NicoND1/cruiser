package net.skydiverlabs.cruiser.inventory.service;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import net.skydiverlabs.beater.inventory.domain.Item;
import net.skydiverlabs.beater.inventory.domain.ItemStat;
import net.skydiverlabs.cruiser.inventory.entity.ItemEntity;
import net.skydiverlabs.cruiser.inventory.entity.ItemRepository;
import net.skydiverlabs.cruiser.inventory.entity.ItemStatEntity;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Singleton
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;
    private final ItemFindService itemFindService;

    @Inject
    public ItemServiceImpl(ItemRepository itemRepository, ItemFindService itemFindService) {
        this.itemRepository = itemRepository;
        this.itemFindService = itemFindService;
    }

    @Override
    @Transactional
    public @NotNull Item addItem(@NotNull String unityName, @NotNull String name, @NotNull String description, @NotNull Collection<ItemStat> itemStats) {
        ItemEntity item = this.itemFindService.findByUnityName(unityName).orElseGet(ItemEntity::new);

        item.setUnityName(unityName);
        item.setName(name);
        item.setDescription(description);
        applyStats(item, itemStats);

        this.itemRepository.save(item);
        return item;
    }

    private void applyStats(ItemEntity item, Collection<ItemStat> itemStats) {
        List<ItemStatEntity> stats = item.getItemStatEntities();
        if (stats == null) {
            stats = new ArrayList<>();
            item.setItemStats(stats);
        }
        stats.clear();

        stats.addAll(itemStats.stream().map(itemStat -> {
            ItemStatEntity itemStatEntity = new ItemStatEntity();
            itemStatEntity.setName(itemStat.getName());
            itemStatEntity.setValue(itemStat.getValue());

            return itemStatEntity;
        }).toList());
    }

    @Override
    @Transactional
    public @NotNull Item removeItem(@NotNull String unityName) {
        ItemEntity item = this.itemFindService.findByUnityName(unityName).orElseThrow(EntityNotFoundException::new);
        this.itemRepository.delete(item);
        return item;
    }

    @Override
    @Transactional
    public @NotNull Item setImageData(@NotNull String unityName, byte[] imageData) {
        ItemEntity item = this.itemFindService.findByUnityName(unityName).orElseThrow(EntityNotFoundException::new);
        item.setImageData(imageData);
        this.itemRepository.save(item);
        return item;
    }
}
