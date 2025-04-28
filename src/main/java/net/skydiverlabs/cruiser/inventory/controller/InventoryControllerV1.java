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

    @Post("/{id}/items/{type}")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryDto.class)))
    HttpResponse<InventoryItemDto> addItem(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String type,
        @NotNull @Body Integer amount
    );

    @Delete("/{id}/items/{type}")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryDto.class)))
    HttpResponse<Void> removeItem(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String type
    );

    @Post("/{id}/items/{type}/amount")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryDto.class)))
    HttpResponse<Void> setItemAmount(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String type,
        @NotNull @Body Integer amount
    );

    @Post("/{id}/items/{type}/equip")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryDto.class)))
    HttpResponse<Void> equip(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String type,
        @NotNull @Body Integer slotIndex
    );

    @Post("/{id}/items/{type}/unequip")
    @Transactional
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryDto.class)))
    HttpResponse<Void> unequipItem(
        @NotNull @PathVariable UUID id,
        @NotNull @PathVariable String type
    );
}
