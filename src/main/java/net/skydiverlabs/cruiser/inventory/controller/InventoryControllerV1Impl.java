package net.skydiverlabs.cruiser.inventory.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.cruiser.controller.AbstractController;
import net.skydiverlabs.cruiser.inventory.domain.InventoryDto;
import net.skydiverlabs.cruiser.inventory.domain.InventoryItem;
import net.skydiverlabs.cruiser.inventory.domain.InventoryItemDto;
import net.skydiverlabs.cruiser.inventory.entity.InventoryEntity;
import net.skydiverlabs.cruiser.inventory.service.InventoryFindService;
import net.skydiverlabs.cruiser.inventory.service.InventoryService;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Controller("/inventory")
public class InventoryControllerV1Impl extends AbstractController implements InventoryControllerV1 {
    private final InventoryFindService inventoryFindService;
    private final InventoryService inventoryService;

    @Inject
    public InventoryControllerV1Impl(InventoryFindService inventoryFindService, InventoryService inventoryService) {
        this.inventoryFindService = inventoryFindService;
        this.inventoryService = inventoryService;
    }

    @Override
    public HttpResponse<InventoryDto> find(@NotNull UUID id) {
        InventoryEntity inventory = this.inventoryFindService.find(id).orElseThrow(EntityNotFoundException::new);
        return response(inventory, InventoryDto::of, HttpResponse::ok);
    }

    @Override
    public HttpResponse<InventoryDto> findByPlayer(@NotNull UUID playerId) {
        InventoryEntity inventory = this.inventoryFindService.findByPlayer(playerId).orElseThrow(EntityNotFoundException::new);
        return response(inventory, InventoryDto::of, HttpResponse::ok);
    }

    @Override
    public HttpResponse<InventoryItemDto> addItem(@NotNull UUID id, @NotNull String type, @NotNull Integer amount) {
        InventoryItem inventoryItem = this.inventoryService.addItem(id, type, amount);
        return response(inventoryItem, InventoryItemDto::of, HttpResponse::ok);
    }

    @Override
    public HttpResponse<Void> removeItem(@NotNull UUID id, @NotNull String type) {
        this.inventoryService.removeItem(id, type);
        return HttpResponse.ok();
    }

    @Override
    public HttpResponse<Void> setItemAmount(@NotNull UUID id, @NotNull String type, @NotNull Integer amount) {
        this.inventoryService.setItemAmount(id, type, amount);
        return HttpResponse.ok();
    }

    @Override
    public HttpResponse<Void> equip(@NotNull UUID id, @NotNull String type, @NotNull Integer slotIndex) {
        this.inventoryService.equipItem(id, type, slotIndex);
        return HttpResponse.ok();
    }

    @Override
    public HttpResponse<Void> unequipItem(@NotNull UUID id, @NotNull String type) {
        this.inventoryService.unequipItem(id, type);
        return HttpResponse.ok();
    }
}
