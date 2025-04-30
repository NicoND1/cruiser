package net.skydiverlabs.cruiser.inventory.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.micronaut.transaction.annotation.Transactional;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import net.skydiverlabs.cruiser.inventory.domain.InventoryDto;
import net.skydiverlabs.cruiser.inventory.domain.InventoryItemDto;
import net.skydiverlabs.cruiser.inventory.domain.InventorySlotDto;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface InventoryControllerV1 {
    @Get("/{id}")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryDto.class)))
    HttpResponse<InventoryDto> find(
        @NotNull @PathVariable UUID id
    );

    @Get("/player/{playerId}")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryDto.class)))
    HttpResponse<InventoryDto> findByPlayer(
        @NotNull @PathVariable UUID playerId
    );

    @Post("/{id}/items/{name}")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryItemDto.class)))
    HttpResponse<InventoryItemDto> addItem(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String name,
        @NotNull @Body Integer amount
    );

    @Delete("/{id}/items/{name}")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryItemDto.class)))
    HttpResponse<InventoryItemDto> removeItem(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String name
    );

    @Post("/{id}/items/{name}/amount")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryDto.class)))
    HttpResponse<InventoryItemDto> setItemAmount(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String name,
        @NotNull @Body Integer amount
    );

    @Post("/{id}/items/{name}/equip")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventorySlotDto.class)))
    HttpResponse<InventorySlotDto> equip(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String name,
        @NotNull @Body Integer slotIndex
    );

    @Post("/{id}/items/{name}/unequip")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventorySlotDto.class)))
    HttpResponse<InventorySlotDto> unequipItem(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String name
    );
}
