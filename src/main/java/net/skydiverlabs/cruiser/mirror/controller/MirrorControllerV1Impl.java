package net.skydiverlabs.cruiser.mirror.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import io.micronaut.security.annotation.Secured;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.beater.controller.AbstractController;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.beater.mirror.domain.Mirror;
import net.skydiverlabs.beater.mirror.domain.MirrorConnectionDto;
import net.skydiverlabs.beater.mirror.domain.MirrorDto;
import net.skydiverlabs.cruiser.mirror.domain.ClientAuthenticateResponse;
import net.skydiverlabs.cruiser.mirror.service.MirrorAuthenticateService;
import net.skydiverlabs.cruiser.mirror.service.MirrorPingService;
import net.skydiverlabs.cruiser.player.entity.session.SessionEntity;
import net.skydiverlabs.cruiser.player.service.session.SessionFindService;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
// TODO: Only callable for a mirror (authentication)?
@Controller("/mirror")
@Secured("ROLE_API")
public class MirrorControllerV1Impl extends AbstractController implements MirrorControllerV1 {
    private final MirrorPingService pingService;
    private final MirrorAuthenticateService authenticateService;
    private final SessionFindService sessionFindService;

    @Inject
    public MirrorControllerV1Impl(MirrorPingService pingService, MirrorAuthenticateService authenticateService, SessionFindService sessionFindService) {
        this.pingService = pingService;
        this.authenticateService = authenticateService;
        this.sessionFindService = sessionFindService;
    }

    @Override
    public RequestResult<MirrorDto> authenticateServer(@NotNull MirrorConnectionDto connection) {
        Mirror mirror = this.authenticateService.authenticateServer(connection);
        return successResult(mirror, MirrorDto::of);
    }

    @Override
    public RequestResult<Void> ping(@NotNull UUID mirrorId) {
        this.pingService.ping(mirrorId, List.of());
        return emptySuccessResult();
    }

    @Override
    public RequestResult<ClientAuthenticateResponse> authenticate(/*@Nullable MirrorConnectionDto connection,*/ String sessionToken) {
        SessionEntity session = this.sessionFindService.findSession(sessionToken).orElseThrow(EntityNotFoundException::new);
        /*if (connection == null) {
            return HttpResponse.ok(true);
        }

        if (!session.getMirrorConnection().matches(connection)) {
            return HttpResponse.ok(false);
        }*/
        return successResult(new ClientAuthenticateResponse(true, false));
    }
}
