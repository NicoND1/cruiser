package net.skydiverlabs.cruiser.mirror.controller;

import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Header;
import io.micronaut.http.annotation.Post;
import jakarta.inject.Inject;
import net.skydiverlabs.cruiser.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnectionDto;
import net.skydiverlabs.cruiser.mirror.domain.MirrorDto;
import net.skydiverlabs.cruiser.mirror.service.MirrorAuthenticateService;
import net.skydiverlabs.cruiser.mirror.service.MirrorPingService;
import net.skydiverlabs.cruiser.player.domain.Player;
import net.skydiverlabs.cruiser.player.domain.PlayerDto;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
// TODO: Only callable for a mirror (authentication)?
@Controller
public class MirrorControllerV1 {
    private final MirrorPingService pingService;
    private final MirrorAuthenticateService authenticateService;

    @Inject
    public MirrorControllerV1(MirrorPingService pingService, MirrorAuthenticateService authenticateService) {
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
    public boolean authenticate(@NotNull MirrorConnectionDto connection, @NotNull String sessionToken) {
        return this.authenticateService.authenticateClient(connection, sessionToken);
    }
}
