package net.skydiverlabs.cruiser.player.service.session;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import io.micronaut.scheduling.annotation.Scheduled;
import io.micronaut.transaction.annotation.Transactional;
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

import java.util.Date;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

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

    @Scheduled(fixedRate = "10s", fixedDelay = "3s")
    @Transactional
    public void clearOldSessions() {
        log.info("Marking old sessions as inactive");
        for (SessionEntity sessionEntity : this.sessionRepository.findByActiveTrue()) {
            Date lastPing = sessionEntity.getLastPing();
            if (lastPing == null) {
                log.info("Trying to mark inactive: " + sessionEntity + " (ID: " + sessionEntity.getId() + ")");
                sessionEntity.setActive(false);
                this.sessionRepository.save(sessionEntity);
                continue;
            }

            long lastPingTime = lastPing.getTime();
            if (lastPingTime + TimeUnit.SECONDS.toMillis(60) < System.currentTimeMillis()) {
                log.info("Session {} is inactive", sessionEntity.getId());
                sessionEntity.setActive(false);
                this.sessionRepository.save(sessionEntity);
            }
        }
    }

    @Override
    public @NotNull Session createSession(@NotNull Player player) {
        if (this.sessionFindService.findActiveSession(player).isPresent()) {
            throw new HttpStatusException(HttpStatus.CONFLICT, "Player already has a session");
        }

        log.debug("Creating session for player: {}", player);

        SessionEntity sessionEntity = new SessionEntity();
        sessionEntity.setState(State.INITIATED);
        sessionEntity.setToken(generateToken(player.getName()));
        sessionEntity.setLastPing(new Date());
        sessionEntity.setActive(true);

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

    @Override
    @Transactional
    public void pingSession(@NotNull String token) {
        SessionEntity sessionEntity = this.sessionFindService.findSession(token).orElseThrow(EntityNotFoundException::new);
        log.debug("Pinging session: {}", sessionEntity);

        sessionEntity.setLastPing(new Date());
        this.sessionRepository.save(sessionEntity);
    }

    private @NotNull String generateToken(@NotNull String authenticationName) {
        //String token = this.tokenGenerator.generateToken(Authentication.build(authenticationName), null)
        //    .orElseThrow(() -> new HttpStatusException(HttpStatus.PRECONDITION_FAILED, "Failed to generate token"));
        //log.debug("Generated token {} for authentication name {}", token, authenticationName);
        String token = Integer.toString(new Random().nextInt(100000000));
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

        if (newState == State.DISCONNECTED || newState == State.DESTROYED) {
            sessionEntity.setActive(false);
        }

        this.sessionRepository.save(sessionEntity);
    }
}
