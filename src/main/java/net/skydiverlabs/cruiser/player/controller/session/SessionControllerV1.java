package net.skydiverlabs.cruiser.player.controller.session;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.micronaut.transaction.annotation.Transactional;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.cruiser.player.domain.session.SessionDto;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface SessionControllerV1 {
    @Get("/{id}")
    @Operation(summary = "Finds a session by ID")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = SessionDto.class)))
    @ApiResponse(
        responseCode = "404",
        description = "Session not found"
    )
    RequestResult<SessionDto> find(
        @NotNull @PathVariable UUID id
    );

    @Get("/token/{token}")
    @Operation(summary = "Finds a session by token")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = SessionDto.class)))
    @ApiResponse(
        responseCode = "404",
        description = "Session not found"
    )
    RequestResult<SessionDto> find(
        @NotNull @PathVariable String token
    );

    @Post
    @Transactional
    @Operation(
        summary = "Creates a new session",
        description = "Searches for a joinable mirror and creates a new session if one is found"
    )
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = SessionDto.class)))
    @ApiResponse(
        responseCode = "409",
        description = "Player already has a session"
    )
    @ApiResponse(
        responseCode = "417",
        description = "No joinable mirror found"
    )
    RequestResult<SessionDto> create(
        @NotNull @Body UUID playerId
    );

    @Post("/token/{token}/ping")
    @Transactional
    @Operation(
        summary = "Pings a session",
        description = "Updates the last ping time of the session with the given ID to prevent automatic timeout"
    )
    @ApiResponse(
        responseCode = "404",
        description = "Session not found"
    )
    RequestResult<Void> ping(
        @NotNull @PathVariable String token
    );

    @Post("/{id}/disband")
    @Transactional
    @Operation(
        summary = "Disbands a session",
        description = "Disbands the session with the given ID making the token invalid"
    )
    @ApiResponse(
        responseCode = "404",
        description = "Session not found"
    )
    RequestResult<Void> disband(
        @NotNull @PathVariable UUID id,
        @Body("false") @Parameter(description = "Whether the player disconnected or timed out") boolean disconnected
    );

    @Post("/{id}/confirm")
    @Transactional
    @Operation(
        summary = "Confirms the connection of the associated player",
        description = "If the session is in the INITIATED state, it will be changed to CONNECTED to confirm the connection"
    )
    @ApiResponse(
        responseCode = "404",
        description = "Session not found"
    )
    @ApiResponse(
        responseCode = "417",
        description = "Session is not in the expected state (INITIATED)"
    )
    RequestResult<Void> confirm(
        @NotNull @PathVariable UUID id
    );
}
