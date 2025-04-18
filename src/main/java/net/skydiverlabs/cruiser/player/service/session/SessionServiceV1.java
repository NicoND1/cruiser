package net.skydiverlabs.cruiser.player.service.session;

import io.micronaut.core.util.StringUtils;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import io.micronaut.security.authentication.Authentication;
import io.micronaut.security.token.jwt.generator.JwtTokenGenerator;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Random;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
@Log4j2
public class SessionServiceV1 implements SessionService {
    private final SessionRepository sessionRepository;
    private final SessionFindService sessionFindService;
    private final PlayerFindService playerFindService;
    private final MirrorFindService mirrorFindService;
    //private final JwtTokenGenerator tokenGenerator;

    @Inject
    public SessionServiceV1(
        SessionRepository sessionRepository, SessionFindService sessionFindService,
        PlayerFindService playerFindService,
        MirrorFindService mirrorFindService
        //JwtTokenGenerator tokenGenerator
    ) {
        this.sessionRepository = sessionRepository;
        this.sessionFindService = sessionFindService;
        this.playerFindService = playerFindService;
        this.mirrorFindService = mirrorFindService;
        //this.tokenGenerator = tokenGenerator;
    }

    @Override
    public @NotNull Session createSession(@NotNull Player player) {
        if (this.sessionFindService.findSession(player).isPresent()) {
            throw new HttpStatusException(HttpStatus.CONFLICT, "Player already has a session");
        }

        log.debug("Creating session for player: {}", player);

        SessionEntity sessionEntity = new SessionEntity();
        sessionEntity.setState(State.INITIATED);
        sessionEntity.setToken(generateToken(player.getName()));

        log.debug("Finding joinable mirror for player: {}", player);
        Mirror joinableMirror = this.mirrorFindService.findJoinableMirror(player)
            .orElseThrow(() -> new HttpStatusException(HttpStatus.EXPECTATION_FAILED, "No joinable mirror found"));
        sessionEntity.setMirrorConnection(MirrorConnectionDto.of(joinableMirror));
        log.debug("Found joinable mirror: {}", sessionEntity.getMirrorConnection());

        PlayerEntity playerEntity = this.playerFindService.find(player.getId()).orElseThrow(EntityNotFoundException::new);
        sessionEntity.setPlayer(playerEntity);

        this.sessionRepository.save(sessionEntity);

        log.debug("Created session: {}", sessionEntity);

        return sessionEntity;
    }

    private @NotNull String generateToken(@NotNull String authenticationName) {
        //String token = this.tokenGenerator.generateToken(Authentication.build(authenticationName), null)
        //    .orElseThrow(() -> new HttpStatusException(HttpStatus.PRECONDITION_FAILED, "Failed to generate token"));
        //log.debug("Generated token {} for authentication name {}", token, authenticationName);
        String token = Integer.toString(new Random().nextInt(10000));
        return token;
    }

    @Override
    public void disbandSession(@NotNull UUID sessionId, boolean disconnected) {
        updateSessionState(sessionId, null, State.DISCONNECTED);
    }

    @Override
    public void confirmConnection(@NotNull UUID sessionId) {
        updateSessionState(sessionId, State.INITIATED, State.CONNECTED);
    }

    private void updateSessionState(@NotNull UUID sessionId, @Nullable State expectedState, @NotNull State newState) {
        SessionEntity sessionEntity = this.sessionFindService.findSession(sessionId).orElseThrow(EntityNotFoundException::new);
        log.debug("Updating session state for id {}: {} -> {}", sessionId, sessionEntity.getState(), newState);

        if (expectedState != null && sessionEntity.getState() != expectedState) {
            throw new HttpStatusException(HttpStatus.EXPECTATION_FAILED, "Session state must be " + expectedState);
        }

        sessionEntity.setState(newState);

        this.sessionRepository.save(sessionEntity);
    }
}
