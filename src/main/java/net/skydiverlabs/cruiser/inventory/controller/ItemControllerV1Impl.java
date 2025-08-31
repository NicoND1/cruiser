package net.skydiverlabs.cruiser.inventory.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.multipart.CompletedFileUpload;
import io.micronaut.security.annotation.Secured;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.beater.controller.AbstractController;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.beater.inventory.controller.ItemControllerV1;
import net.skydiverlabs.beater.inventory.domain.AddItemRequest;
import net.skydiverlabs.beater.inventory.domain.Item;
import net.skydiverlabs.beater.inventory.domain.ItemDto;
import net.skydiverlabs.beater.inventory.domain.ItemStat;
import net.skydiverlabs.beater.inventory.domain.exception.ItemImageUploadException;
import net.skydiverlabs.cruiser.inventory.entity.ItemEntity;
import net.skydiverlabs.cruiser.inventory.service.InventoryFindService;
import net.skydiverlabs.cruiser.inventory.service.ItemFindService;
import net.skydiverlabs.cruiser.inventory.service.ItemServiceImpl;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.List;

/**
 * @author Nico_ND1
 */
@Controller("/items")
@Secured("ROLE_API")
@Log4j2
public class ItemControllerV1Impl extends AbstractController implements ItemControllerV1 {
    private final InventoryFindService inventoryFindService;
    private final ItemServiceImpl itemService;
    private final ItemFindService itemFindService;

    @Inject
    public ItemControllerV1Impl(InventoryFindService inventoryFindService, ItemServiceImpl itemService, ItemFindService itemFindService) {
        this.inventoryFindService = inventoryFindService;
        this.itemService = itemService;
        this.itemFindService = itemFindService;
    }

    @Override
    public RequestResult<List<ItemDto>> getAllItems() {
        return successResult(this.inventoryFindService.getAllItems().stream()
            .map(ItemDto::of)
            .toList());
    }

    @Override
    public RequestResult<?> uploadItemImage(@NotNull String unityName, CompletedFileUpload imageUpload) {
        try {
            this.itemService.setImageData(unityName, imageUpload.getBytes());
            return emptySuccessResult();
        } catch (IOException e) {
            log.error("Failed to upload item image", e);
            throw new ItemImageUploadException(e, unityName);
        }
    }

    @Override
    public byte[] getItemImage(@NotNull String unityName) {
        ItemEntity item = this.itemFindService.findByUnityName(unityName).orElseThrow(EntityNotFoundException::new);
        return item.getImageData();
    }

    @Override
    public RequestResult<ItemDto> addItem(@NotNull String unityName, @NotNull AddItemRequest addRequest) {
        Item item = this.itemService.addItem(
            unityName,
            addRequest.getName(), addRequest.getDescription(),
            addRequest.getStats().stream().map(ItemStat.class::cast).toList()
        );
        return successResult(item, ItemDto::of);
    }

    @Override
    public RequestResult<ItemDto> deleteItem(@NotNull String unityName) {
        Item item = this.itemService.removeItem(unityName);
        return successResult(item, ItemDto::of);
    }
}
