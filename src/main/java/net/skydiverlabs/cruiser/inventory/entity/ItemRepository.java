package net.skydiverlabs.cruiser.inventory.entity;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ItemRepository extends JpaRepository<ItemEntity, UUID> {
    @NotNull Optional<ItemEntity> findItemByUnityName(@NotNull String unityName);
}