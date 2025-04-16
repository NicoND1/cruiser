package net.skydiverlabs.cruiser.player.entity.platform;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Repository
public interface PlatformRepository extends JpaRepository<PlatformEntity, UUID> {
    @NotNull Optional<PlatformEntity> findByName(@NotNull String name);
}
