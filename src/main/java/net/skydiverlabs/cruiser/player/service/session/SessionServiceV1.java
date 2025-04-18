package net.skydiverlabs.cruiser.player.service.session;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import io.micronaut.security.authentication.Authentication;
import io.micronaut.security.token.jwt.generator.JwtTokenGenerator;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.cruiser.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnectionDto;
import net.skydiverlabs.cruiser.mirror.service.MirrorFindService;
import net.skydiverlabs.cruiser.player.domain.Player;
import net.skydiverlabs.cruiser.player.domain.session.Session;
import net.skydiverlabs.cruiser.player.domain.session.Session.State;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import net.skydiverlabs.cruiser.player.entity.session.SessionEntity;
import net.skydiverlabs.cruiser.player.entity.session.SessionRepository;
import net.skydiverlabs.cruiser.player.service.PlayerFindService;
import org.hibernate.annotations.Cache;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * @author Nico_ND1
 */
@Singleton
public class SessionServiceV1 implements SessionService {
    private final SessionRepository sessionRepository;
    private final SessionFindService sessionFindService;
    private final PlayerFindService playerFindService;
    private final MirrorFindService mirrorFindService;
    private final JwtTokenGenerator tokenGenerator;

    @Inject
    public SessionServiceV1(SessionRepository sessionRepository, SessionFindService sessionFindService, PlayerFindService playerFindService, MirrorFindService mirrorFindService, JwtTokenGenerator tokenGenerator) {
        this.sessionRepository = sessionRepository;
        this.sessionFindService = sessionFindService;
        this.playerFindService = playerFindService;
        this.mirrorFindService = mirrorFindService;
        this.tokenGenerator = tokenGenerator;
    }

    @Override
    @Cache()
    public @NotNull Session createSession(@NotNull Player player) {
        if (this.sessionFindService.findSession(player).isPresent()) {
            throw new HttpStatusException(HttpStatus.CONFLICT, "Player already has a session");
        }

        SessionEntity sessionEntity = new SessionEntity();
        sessionEntity.setState(State.INITIATED);
        sessionEntity.setToken(generateToken(player.getName()));

        Mirror joinableMirror = this.mirrorFindService.findJoinableMirror(player)
            .orElseThrow(() -> new HttpStatusException(HttpStatus.EXPECTATION_FAILED, "No joinable mirror found"));
        sessionEntity.setMirrorConnection(MirrorConnectionDto.of(joinableMirror));

        PlayerEntity playerEntity = this.playerFindService.find(player.getId()).orElseThrow(EntityNotFoundException::new);
        sessionEntity.setPlayer(playerEntity);

        this.sessionRepository.save(sessionEntity);

        return sessionEntity;
    }

    private @NotNull String generateToken(@NotNull String authenticationName) {
        return this.tokenGenerator.generateToken(Authentication.build(authenticationName), null)
            .orElseThrow(() -> new HttpStatusException(HttpStatus.PRECONDITION_FAILED, "Failed to generate token"));
    }

    @Override
    public void disbandSession(@NotNull Player player, boolean disconnected) {
        updateSessionState(player, null, State.DISCONNECTED);
    }

    @Override
    public void confirmConnection(@NotNull Player player) {
        updateSessionState(player, State.INITIATED, State.CONNECTED);
    }

    private void updateSessionState(@NotNull Player player, @Nullable State expectedState, @NotNull State newState) {
        SessionEntity sessionEntity = this.sessionFindService.findSession(player).orElseThrow(EntityNotFoundException::new);
        if (expectedState != null && sessionEntity.getState() != expectedState) {
            throw new HttpStatusException(HttpStatus.EXPECTATION_FAILED, "Session state must be " + expectedState);
        }

        sessionEntity.setState(newState);

        this.sessionRepository.save(sessionEntity);
    }
}
