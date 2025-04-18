package net.skydiverlabs.cruiser.mirror.service;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.cruiser.mirror.entity.MirrorEntity;
import net.skydiverlabs.cruiser.mirror.entity.MirrorRepository;
import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
public class MirrorPingServiceV1 implements MirrorPingService {
    private final MirrorRepository mirrorRepository;

    @Inject
    public MirrorPingServiceV1(MirrorRepository mirrorRepository) {
        this.mirrorRepository = mirrorRepository;
    }

    @Override
    public void ping(@NotNull UUID mirrorId, @NotNull List<Player> players) {
        MirrorEntity mirrorEntity = this.mirrorRepository.findById(mirrorId).orElseThrow(EntityNotFoundException::new);
        // TODO: players

        mirrorEntity.setLastUpdate(new Date());

        this.mirrorRepository.save(mirrorEntity);
    }
}
