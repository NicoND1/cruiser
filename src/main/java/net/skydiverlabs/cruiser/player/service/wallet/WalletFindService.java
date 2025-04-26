package net.skydiverlabs.cruiser.player.service.wallet;

import net.skydiverlabs.cruiser.player.entity.wallet.WalletEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

public interface WalletFindService {
    @NotNull Optional<WalletEntity> find(@NotNull UUID id);

    @NotNull Optional<WalletEntity> findByPlayer(@NotNull UUID playerId);
}
