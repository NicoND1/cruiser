package net.skydiverlabs.cruiser.inventory.service;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import net.skydiverlabs.cruiser.inventory.domain.Item;
import net.skydiverlabs.cruiser.inventory.domain.ItemStat;
import net.skydiverlabs.cruiser.inventory.entity.ItemEntity;
import net.skydiverlabs.cruiser.inventory.entity.ItemRepository;
import net.skydiverlabs.cruiser.inventory.entity.ItemStatEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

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
    public @NotNull Item addItem(@NotNull String unityName, @NotNull String description, int price, int weight, Collection<ItemStat> itemStats) {
        ItemEntity item = itemFindService.findByUnityName(unityName).orElseGet(ItemEntity::new);

        item.setUnityName(unityName);
        item.setDescription(description);
        item.setPrice(price);
        item.setWeight(weight);

        item.setItemStats(itemStats.stream().map(itemStat -> {
            ItemStatEntity itemStatEntity = new ItemStatEntity();
            itemStatEntity.setName(itemStat.getName());
            itemStatEntity.setValue(itemStat.getValue());

            return itemStatEntity;
        }).toList());

        this.itemRepository.save(item);
        return item;
    }

    @Override
    @Transactional
    public @NotNull Item removeItem(@NotNull String unityName) {
        ItemEntity item = itemFindService.findByUnityName(unityName).orElseThrow(EntityNotFoundException::new);
        this.itemRepository.delete(item);
        return item;
    }
}
