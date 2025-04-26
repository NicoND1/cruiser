package net.skydiverlabs.cruiser.player.controller.wallet;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import net.skydiverlabs.cruiser.player.domain.wallet.TransactionDto;
import net.skydiverlabs.cruiser.player.domain.wallet.TransactionRequest;
import net.skydiverlabs.cruiser.player.domain.wallet.WalletDto;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Controller("/wallet")
public interface WalletController {
    @Get("/{id}")
    @Operation(summary = "Finds a wallet by ID")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = WalletDto.class)))
    @ApiResponse(
            responseCode = "404",
            description = "Wallet not found"
    )
    HttpResponse<WalletDto> find(
            @NotNull @PathVariable UUID id
    );

    @Get("/player/{id}")
    @Operation(summary = "Finds a wallet by Player ID")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = WalletDto.class)))
    @ApiResponse(
            responseCode = "404",
            description = "Wallet not found"
    )
    HttpResponse<WalletDto> findByPlayer(
            @NotNull @PathVariable UUID id
    );

    @Post
    @Operation(summary = "Creates a new transaction")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = TransactionDto.class)))
    @ApiResponse(
            responseCode = "412",
            description = "Insufficient account coverage"
    )
    HttpResponse<TransactionDto> create(
            @NotNull @Body @Parameter(description = "The parameters to create a new transaction") TransactionRequest request
    );
}
