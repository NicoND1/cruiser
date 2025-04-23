package net.skydiverlabs.cruiser.player.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import net.skydiverlabs.cruiser.player.domain.PlayerDto;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface PlayerControllerV1 {
    @Get("/{id}")
    @Operation(summary = "Finds a player by ID")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDto.class)))
    @ApiResponse(
        responseCode = "404",
        description = "Player not found"
    )
    HttpResponse<PlayerDto> find(
        @NotNull @PathVariable UUID id
    );

    @Get("/name/{name}")
    @Operation(summary = "Finds a player by name")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDto.class)))
    @ApiResponse(
        responseCode = "404",
        description = "Player not found"
    )
    HttpResponse<PlayerDto> find(
        @NotNull @PathVariable String name
    );

    @Post
    @Operation(summary = "Creates a new player")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDto.class)))
    @ApiResponse(
        responseCode = "409",
        description = "Player name already exists"
    )
    HttpResponse<PlayerDto> create(
        @NotNull @Body @Parameter(description = "Name of the player") String name
    );
}
