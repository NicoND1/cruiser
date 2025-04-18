package net.skydiverlabs.cruiser.player.controller.session;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import net.skydiverlabs.cruiser.player.domain.session.SessionDto;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Controller("/session")
public interface SessionControllerV1 {
    @Get("/{id}")
    @Operation(summary = "Finds a session by ID")
    @ApiResponse(
        content = @Content(mediaType = "application/json", schema = @Schema(implementation = SessionDto.class))
    )
    @ApiResponse(
        responseCode = "404",
        description = "Session not found"
    )
    HttpResponse<SessionDto> find(
        @NotNull @PathVariable UUID id
    );

    @Get("/{token}")
    @Operation(summary = "Finds a session by token")
    @ApiResponse(
        content = @Content(mediaType = "application/json", schema = @Schema(implementation = SessionDto.class))
    )
    @ApiResponse(
        responseCode = "404",
        description = "Session not found"
    )
    HttpResponse<SessionDto> find(
        @NotNull @PathVariable String token
    );

    @Post
    @Operation(
        summary = "Creates a new session",
        description = "Searches for a joinable mirror and creates a new session if one is found"
    )
    @ApiResponse(
        content = @Content(mediaType = "application/json", schema = @Schema(implementation = SessionDto.class))
    )
    @ApiResponse(
        responseCode = "409",
        description = "Player already has a session"
    )
    @ApiResponse(
        responseCode = "417",
        description = "No joinable mirror found"
    )
    HttpResponse<SessionDto> create(
        @NotNull @Body UUID playerId
    );

    @Post("/{id}/disband")
    @Operation(
        summary = "Disbands a session",
        description = "Disbands the session with the given ID making the token invalid"
    )
    @ApiResponse(
        responseCode = "404",
        description = "Session not found"
    )
    HttpResponse<Void> disband(
        @NotNull @PathVariable UUID id,
        @Body("false") @Parameter(description = "Whether the player disconnected or timed out") boolean disconnected
    );

    @Post("/{id}/confirm")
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
    HttpResponse<Void> confirm(
        @NotNull @PathVariable UUID id
    );
}
