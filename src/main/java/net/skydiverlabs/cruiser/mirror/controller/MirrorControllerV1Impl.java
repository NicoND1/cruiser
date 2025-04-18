package net.skydiverlabs.cruiser.mirror.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Header;
import io.micronaut.http.annotation.Post;
import jakarta.inject.Inject;
import net.skydiverlabs.cruiser.controller.AbstractController;
import net.skydiverlabs.cruiser.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnection;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnectionDto;
import net.skydiverlabs.cruiser.mirror.domain.MirrorDto;
import net.skydiverlabs.cruiser.mirror.domain.Network;
import net.skydiverlabs.cruiser.mirror.service.MirrorAuthenticateService;
import net.skydiverlabs.cruiser.mirror.service.MirrorPingService;
import net.skydiverlabs.cruiser.player.domain.Player;
import net.skydiverlabs.cruiser.player.domain.PlayerDto;
import net.skydiverlabs.cruiser.player.domain.session.Session;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
// TODO: Only callable for a mirror (authentication)?
@Controller("/mirror")
public class MirrorControllerV1Impl extends AbstractController implements MirrorControllerV1 {
    private final MirrorPingService pingService;
    private final MirrorAuthenticateService authenticateService;

    @Inject
    public MirrorControllerV1Impl(MirrorPingService pingService, MirrorAuthenticateService authenticateService) {
        this.pingService = pingService;
        this.authenticateService = authenticateService;
    }

    @Post("/mirror/server/authenticate")
    public @NotNull MirrorDto authenticate(@NotNull MirrorConnectionDto connection) {
        Mirror authenticated = this.authenticateService.authenticateServer(connection);
        return MirrorDto.of(authenticated);
    }

    @Post("/mirror/ping")
    public void ping(
        @NotNull @Header UUID mirrorId,
        @NotNull @Body List<PlayerDto> players
    ) {
        this.pingService.ping(mirrorId, players.stream().map(Player.class::cast).toList());
    }

    @Post("/mirror/client/authenticate")
    public boolean authenticate(
        @NotNull @Network MirrorConnection connection,
        @NotNull String sessionToken
    ) {
        return this.authenticateService.authenticateClient(connection, sessionToken);
    }

    @Override
    public HttpResponse<MirrorDto> authenticateServer(@NotNull MirrorConnection connection) {
        Mirror mirror = this.authenticateService.authenticateServer(connection);
        return response(mirror, MirrorDto::of, HttpResponse::ok);
    }

    @Override
    public HttpResponse<Void> ping(@NotNull UUID mirrorId) {
        this.pingService.ping(mirrorId, List.of());
        return HttpResponse.ok();
    }

    @Override
    public HttpResponse<Boolean> authenticate(@Nullable MirrorConnection connection, Session session) {
        if (connection == null) {
            return HttpResponse.ok(true);
        }

        if (!session.getMirrorConnection().matches(connection)) {
            return HttpResponse.ok(false);
        }

        return HttpResponse.ok(true);
    }
}
