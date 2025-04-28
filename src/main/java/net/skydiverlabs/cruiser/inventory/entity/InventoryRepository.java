package net.skydiverlabs.cruiser.inventory.entity;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Repository
public interface InventoryRepository extends JpaRepository<InventoryEntity, UUID> {
    @NotNull Optional<InventoryEntity> findByOwningPlayer_Id(@NotNull UUID playerId);
}
