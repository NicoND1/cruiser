package net.skydiverlabs.cruiser.mirror.controller;

import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Header;
import io.micronaut.http.annotation.Post;
import io.micronaut.transaction.annotation.Transactional;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.beater.mirror.domain.MirrorConnectionDto;
import net.skydiverlabs.beater.mirror.domain.MirrorDto;
import net.skydiverlabs.cruiser.mirror.domain.ClientAuthenticateResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface MirrorControllerV1 {
    @Post("/server/authenticate")
    @Transactional
    @Operation(summary = "Authenticate the server to be able to ping periodically")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = MirrorDto.class)))
    RequestResult<MirrorDto> authenticateServer(
        @NotNull @Body @Parameter(
            description = "Mirror connection info",
            schema = @Schema(implementation = MirrorConnectionDto.class)
        ) MirrorConnectionDto connection
    );

    @Post("/server/ping")
    @Transactional
    @Operation(summary = "Ping the server to update availability")
    RequestResult<Void> ping(
        @NotNull @Header("Mirror-Id") @Parameter(description = "Id of the pinging mirror") UUID mirrorId
    );

    @Post("/client/authenticate")
    @Transactional
    @Operation(summary = "Authenticate the client to verify a session action")
    RequestResult<ClientAuthenticateResponse> authenticate(
        /*@Nullable @Network @Parameter(
            description = "Optional mirror connection info to verify with the session's mirror",
            schema = @Schema(implementation = MirrorConnectionDto.class)
        ) MirrorConnectionDto connection,*/
        @Body String sessionToken
    );
}
