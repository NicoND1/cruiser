package net.skydiverlabs.cruiser.mirror.entity;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Repository
public interface MirrorRepository extends JpaRepository<MirrorEntity, UUID> {
}
