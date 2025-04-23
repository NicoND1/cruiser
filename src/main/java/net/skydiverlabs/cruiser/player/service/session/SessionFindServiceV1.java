package net.skydiverlabs.cruiser.player.service.session;

import jakarta.inject.Singleton;
import net.skydiverlabs.cruiser.player.domain.Player;
import net.skydiverlabs.cruiser.player.entity.session.SessionEntity;
import net.skydiverlabs.cruiser.player.entity.session.SessionRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
public class SessionFindServiceV1 implements SessionFindService {
    private final SessionRepository sessionRepository;

    public SessionFindServiceV1(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Override
    public @NotNull Optional<SessionEntity> findSession(@NotNull UUID id) {
        return this.sessionRepository.findById(id);
    }

    @Override
    public @NotNull Optional<SessionEntity> findSession(@NotNull Player player) {
        return this.sessionRepository.findByPlayer_Id(player.getId());
    }

    @Override
    public @NotNull Optional<SessionEntity> findActiveSession(@NotNull Player player) {
        return this.sessionRepository.findByPlayer_IdAndActiveTrue(player.getId());
    }

    @Override
    public @NotNull Optional<SessionEntity> findSession(@NotNull String sessionToken) {
        return this.sessionRepository.findByToken(sessionToken);
    }
}
