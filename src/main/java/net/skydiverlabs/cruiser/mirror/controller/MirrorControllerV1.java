package net.skydiverlabs.cruiser.mirror.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Header;
import io.micronaut.http.annotation.Post;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnection;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnectionDto;
import net.skydiverlabs.cruiser.mirror.domain.MirrorDto;
import net.skydiverlabs.cruiser.mirror.domain.Network;
import net.skydiverlabs.cruiser.player.domain.session.Authenticated;
import net.skydiverlabs.cruiser.player.domain.session.Session;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Controller("/mirror")
public interface MirrorControllerV1 {
    @Post("/mirror/server/authenticate")
    @Operation(summary = "Authenticate the server to be able to ping periodically")
    @ApiResponse(content = @Content(mediaType = "application/json", schema = @Schema(implementation = MirrorDto.class)))
    HttpResponse<MirrorDto> authenticateServer(
        @NotNull @Network @Parameter(
            description = "Mirror connection info",
            schema = @Schema(implementation = MirrorConnectionDto.class)
        ) MirrorConnection connection
    );

    @Post("/mirror/server/ping")
    @Operation(summary = "Ping the server to update availability")
    HttpResponse<Void> ping(
        @NotNull @Header("Mirror-Id") @Parameter(description = "Id of the pinging mirror") UUID mirrorId
    );

    @Post("/mirror/client/authenticate")
    @Operation(summary = "Authenticate the client to verify a session action")
    HttpResponse<Boolean> authenticate(
        @Nullable @Network @Parameter(
            description = "Optional mirror connection info to verify with the session's mirror",
            schema = @Schema(implementation = MirrorConnectionDto.class)
        ) MirrorConnection connection,
        @Authenticated Session session
    );
}
