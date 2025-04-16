package net.skydiverlabs.cruiser.player.entity.session;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Repository
public interface SessionRepository extends JpaRepository<SessionEntity, UUID> {
    @NotNull Optional<SessionEntity> findByPlayer_Id(@NotNull UUID playerId);
}
