package net.skydiverlabs.cruiser.player.entity.platform;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Repository
public interface PlatformLinkRepository extends JpaRepository<PlatformLinkEntity, UUID> {
    @NotNull Collection<PlatformLinkEntity> findByPlatform_Id(@NotNull UUID platformId);
}
