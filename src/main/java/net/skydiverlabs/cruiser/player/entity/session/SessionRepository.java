package net.skydiverlabs.cruiser.player.entity.session;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import net.skydiverlabs.cruiser.player.domain.session.Session;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Repository
public interface SessionRepository extends JpaRepository<SessionEntity, UUID> {
    SessionEntity findByPlayerAndStateEquals(PlayerEntity player, Session.State state);

    @NotNull Optional<SessionEntity> findByPlayer_Id(@NotNull UUID playerId);

    @NotNull Optional<SessionEntity> findByToken(@NotNull String sessionToken);
}
