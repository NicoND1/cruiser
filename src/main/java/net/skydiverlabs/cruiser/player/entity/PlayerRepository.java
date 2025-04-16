package net.skydiverlabs.cruiser.player.entity;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Repository
public interface PlayerRepository extends JpaRepository<PlayerEntity, UUID> {
}
