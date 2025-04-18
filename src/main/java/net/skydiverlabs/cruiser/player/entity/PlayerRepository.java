package net.skydiverlabs.cruiser.player.entity;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Repository
public interface PlayerRepository extends JpaRepository<PlayerEntity, UUID> {
    @NotNull Optional<PlayerEntity> findByName(@NotNull String name);
}
