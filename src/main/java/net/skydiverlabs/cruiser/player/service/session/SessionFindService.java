package net.skydiverlabs.cruiser.player.service.session;

import net.skydiverlabs.cruiser.player.domain.Player;
import net.skydiverlabs.cruiser.player.entity.session.SessionEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface SessionFindService {
    @NotNull Optional<SessionEntity> findSession(@NotNull UUID id);

    @NotNull Optional<SessionEntity> findSession(@NotNull Player player);

    @NotNull Optional<SessionEntity> findActiveSession(@NotNull Player player);

    // TODO: only valid sessions? maybe only in session [entity]?
    @NotNull Optional<SessionEntity> findSession(@NotNull String sessionToken);
}
