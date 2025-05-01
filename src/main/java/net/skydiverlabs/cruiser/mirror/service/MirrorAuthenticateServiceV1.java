package net.skydiverlabs.cruiser.mirror.service;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.cruiser.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnection;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnectionDto;
import net.skydiverlabs.cruiser.mirror.entity.MirrorEntity;
import net.skydiverlabs.cruiser.mirror.entity.MirrorRepository;
import net.skydiverlabs.cruiser.player.entity.session.SessionEntity;
import net.skydiverlabs.cruiser.player.service.session.SessionFindService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Date;

/**
 * @author Nico_ND1
 */
@Singleton
@Log4j2
public class MirrorAuthenticateServiceV1 implements MirrorAuthenticateService {
    private final MirrorRepository mirrorRepository;
    private final SessionFindService sessionFindService;

    @Inject
    public MirrorAuthenticateServiceV1(MirrorRepository mirrorRepository, SessionFindService sessionFindService) {
        this.mirrorRepository = mirrorRepository;
        this.sessionFindService = sessionFindService;
    }

    @Override
    public @NotNull Mirror authenticateServer(@NotNull MirrorConnection connection) {
        log.info("Authenticating server: " + connection.getHost() + ":" + connection.getPort());
        MirrorEntity mirrorEntity = new MirrorEntity();
        mirrorEntity.setLastUpdate(new Date());
        mirrorEntity.setHost(connection.getHost());
        mirrorEntity.setPort(connection.getPort());
        mirrorEntity.setActive(true);

        this.mirrorRepository.save(mirrorEntity);

        return mirrorEntity;
    }

    @Override
    public boolean authenticateClient(@Nullable MirrorConnection connection, @NotNull String sessionToken) {
        SessionEntity sessionEntity = this.sessionFindService.findSession(sessionToken).orElseThrow(EntityNotFoundException::new);

        if (connection != null) {
            MirrorConnectionDto mirrorConnection = sessionEntity.getMirrorConnection();
            if (mirrorConnection.getHost().equals(connection.getHost()) && mirrorConnection.getPort() == connection.getPort()) {
                return true;
            }
        }

        return true;
    }
}
