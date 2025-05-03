package net.skydiverlabs.cruiser.player.controller.session;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import io.micronaut.security.annotation.Secured;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.beater.controller.AbstractController;
import net.skydiverlabs.cruiser.player.domain.session.Session;
import net.skydiverlabs.cruiser.player.domain.session.SessionDto;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import net.skydiverlabs.cruiser.player.entity.session.SessionEntity;
import net.skydiverlabs.cruiser.player.service.PlayerFindService;
import net.skydiverlabs.cruiser.player.service.session.SessionFindService;
import net.skydiverlabs.cruiser.player.service.session.SessionService;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Controller("/session")
@Secured("ROLE_API")
public class SessionControllerV1Impl extends AbstractController implements SessionControllerV1 {
    private final SessionService service;
    private final SessionFindService findService;
    private final PlayerFindService playerFindService;

    @Inject
    public SessionControllerV1Impl(SessionService service, SessionFindService findService, PlayerFindService playerFindService) {
        this.service = service;
        this.findService = findService;
        this.playerFindService = playerFindService;
    }

    @Override
    public HttpResponse<SessionDto> find(@NotNull UUID id) {
        SessionEntity session = this.findService.findSession(id).orElseThrow(EntityNotFoundException::new);
        return response(session, SessionDto::of, HttpResponse::ok);
    }

    @Override
    public HttpResponse<SessionDto> find(@NotNull String token) {
        SessionEntity session = this.findService.findSession(token).orElseThrow(EntityNotFoundException::new);
        return response(session, SessionDto::of, HttpResponse::ok);
    }

    @Override
    public HttpResponse<SessionDto> create(@NotNull UUID playerId) {
        PlayerEntity player = this.playerFindService.find(playerId).orElseThrow(EntityNotFoundException::new);
        Session session = this.service.createSession(player);
        return response(session, SessionDto::of, HttpResponse::created);
    }

    @Override
    public HttpResponse<Void> ping(@NotNull String token) {
        this.service.pingSession(token);
        return HttpResponse.ok();
    }

    @Override
    public HttpResponse<Void> disband(@NotNull UUID id, boolean disconnected) {
        this.service.disbandSession(id, disconnected);
        return HttpResponse.ok();
    }

    @Override
    public HttpResponse<Void> confirm(@NotNull UUID id) {
        this.service.confirmConnection(id);
        return HttpResponse.ok();
    }
}
