package net.skydiverlabs.cruiser.player.entity.session;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import net.skydiverlabs.cruiser.player.domain.session.Session;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Repository
public interface SessionRepository extends JpaRepository<SessionEntity, UUID> {
    @NotNull SessionEntity findByPlayerAndStateEquals(PlayerEntity player, Session.State state);

    @NotNull Collection<SessionEntity> findByActiveTrue();

    @NotNull Optional<SessionEntity> findByPlayer_Id(@NotNull UUID playerId);

    @NotNull Optional<SessionEntity> findByToken(@NotNull String sessionToken);

    @NotNull Optional<SessionEntity> findByPlayer_IdAndActiveTrue(@NotNull UUID playerId);
}
