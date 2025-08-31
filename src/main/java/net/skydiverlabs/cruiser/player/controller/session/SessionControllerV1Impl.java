package net.skydiverlabs.cruiser.player.controller.session;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import io.micronaut.security.annotation.Secured;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.beater.controller.AbstractController;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.cruiser.player.domain.session.SessionDto;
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
    public RequestResult<SessionDto> find(@NotNull UUID id) {
        SessionEntity session = this.findService.findSession(id).orElseThrow(EntityNotFoundException::new);
        return successResult(session, SessionDto::of);
    }

    @Override
    public RequestResult<SessionDto> find(@NotNull String token) {
        SessionEntity session = this.findService.findSession(token).orElseThrow(EntityNotFoundException::new);
        return successResult(session, SessionDto::of);
    }

    @Override
    public RequestResult<SessionDto> create(@NotNull UUID playerId) {
        throw new UnsupportedOperationException(); // TODO: not possible anymore because matchmaking handles this
    }

    @Override
    public RequestResult<Void> ping(@NotNull String token) {
        this.service.pingSession(token);
        return emptySuccessResult();
    }

    @Override
    public RequestResult<Void> disband(@NotNull UUID id, boolean disconnected) {
        this.service.disbandSession(id, disconnected);
        return emptySuccessResult();
    }

    @Override
    public RequestResult<Void> confirm(@NotNull UUID id) {
        this.service.confirmConnection(id);
        return emptySuccessResult();
    }
}
