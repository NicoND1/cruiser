package net.skydiverlabs.cruiser.player.entity.wallet;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface WalletRepository extends JpaRepository<WalletEntity, UUID> {
    @NotNull Optional<WalletEntity> findByPlayer_Id(UUID id);
}
