package net.skydiverlabs.cruiser.inventory.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.security.annotation.Secured;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.beater.controller.AbstractController;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.beater.inventory.controller.InventoryControllerV1;
import net.skydiverlabs.beater.inventory.domain.InventoryDto;
import net.skydiverlabs.beater.inventory.domain.InventoryItem;
import net.skydiverlabs.beater.inventory.domain.InventoryItemDto;
import net.skydiverlabs.beater.inventory.domain.InventorySlotDto;
import net.skydiverlabs.cruiser.inventory.entity.InventoryEntity;
import net.skydiverlabs.cruiser.inventory.service.InventoryFindService;
import net.skydiverlabs.cruiser.inventory.service.InventoryService;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Controller("/inventory")
@Secured("ROLE_API")
@Log4j2
public class InventoryControllerV1Impl extends AbstractController implements InventoryControllerV1 {
    private final InventoryFindService inventoryFindService;
    private final InventoryService inventoryService;

    @Inject
    public InventoryControllerV1Impl(InventoryFindService inventoryFindService, InventoryService inventoryService) {
        this.inventoryFindService = inventoryFindService;
        this.inventoryService = inventoryService;
    }

    @Override
    public RequestResult<InventoryDto> find(@NotNull UUID id) {
        InventoryEntity inventory = this.inventoryFindService.find(id).orElseThrow(EntityNotFoundException::new);
        return successResult(inventory, InventoryDto::of);
    }

    @Override
    public RequestResult<InventoryDto> findByPlayer(@NotNull UUID playerId) {
        InventoryEntity inventory = this.inventoryFindService.findByPlayer(playerId).orElseThrow(EntityNotFoundException::new);
        return successResult(inventory, InventoryDto::of);
    }

    @Override
    public RequestResult<InventoryItemDto> addItem(@NotNull UUID id, @NotNull String name, @NotNull Integer amount) {
        InventoryItem inventoryItem = this.inventoryService.addItem(id, name, amount);
        return successResult(inventoryItem, InventoryItemDto::of);
    }

    @Override
    public RequestResult<InventoryItemDto> removeItem(@NotNull UUID id, @NotNull String name) {
        InventoryItem inventoryItem = this.inventoryService.removeItem(id, name);
        return successResult(inventoryItem, InventoryItemDto::of);
    }

    @Override
    public RequestResult<InventoryItemDto> setItemAmount(@NotNull UUID id, @NotNull String name, @NotNull Integer amount) {
        this.inventoryService.setItemAmount(id, name, amount);
        return emptySuccessResult();
    }

    @Override
    public RequestResult<InventorySlotDto> equip(@NotNull UUID id, @NotNull String name, @NotNull Integer slotIndex) {
        this.inventoryService.equipItem(id, name, slotIndex);
        return emptySuccessResult();
    }

    @Override
    public RequestResult<InventorySlotDto> unequipItem(@NotNull UUID id, @NotNull String name) {
        this.inventoryService.unequipItem(id, name);
        return emptySuccessResult();
    }
}
