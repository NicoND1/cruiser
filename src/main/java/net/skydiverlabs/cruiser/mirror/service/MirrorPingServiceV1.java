package net.skydiverlabs.cruiser.mirror.service;

import io.micronaut.scheduling.annotation.Scheduled;
import io.micronaut.transaction.annotation.Transactional;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.cruiser.mirror.entity.MirrorEntity;
import net.skydiverlabs.cruiser.mirror.entity.MirrorRepository;
import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * @author Nico_ND1
 */
@Singleton
@Log4j2
public class MirrorPingServiceV1 implements MirrorPingService {
    private final MirrorRepository mirrorRepository;

    @Inject
    public MirrorPingServiceV1(MirrorRepository mirrorRepository) {
        this.mirrorRepository = mirrorRepository;
    }

    @Scheduled(fixedRate = "10s", fixedDelay = "3s")
    @Transactional
    public void clearOldSessions() {
        log.info("Marking old sessions as inactive");
        for (MirrorEntity mirrorEntity : this.mirrorRepository.findByActiveTrue()) {
            Date lastPing = mirrorEntity.getLastUpdate();
            long lastPingTime = lastPing.getTime();

            if (lastPingTime + TimeUnit.SECONDS.toMillis(60) < System.currentTimeMillis()) {
                log.info("Session {} is inactive", mirrorEntity.getId());
                mirrorEntity.setActive(false);
                this.mirrorRepository.save(mirrorEntity);
            }
        }
    }

    @Override
    @Transactional
    public void ping(@NotNull UUID mirrorId, @NotNull List<Player> players) {
        MirrorEntity mirrorEntity = this.mirrorRepository.findById(mirrorId).orElseThrow(EntityNotFoundException::new);
        // TODO: players

        mirrorEntity.setLastUpdate(new Date());
        mirrorEntity.setActive(true);

        this.mirrorRepository.save(mirrorEntity);
    }
}
