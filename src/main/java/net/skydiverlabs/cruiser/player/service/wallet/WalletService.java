package net.skydiverlabs.cruiser.player.service.wallet;

import net.skydiverlabs.cruiser.player.domain.wallet.Transaction;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public interface WalletService {
    @NotNull Transaction newTransaction(
            @NotNull UUID walletId,
            @NotNull String reference,
            @NotNull String currencyName,
            long amount,
            @NotNull String cause
    );

    // TODO: Nix für jetzt -Nico (22) meldet sich freiwillig das später zu implementieren. Unterschrieben: Nico Didszuweit
    void revertTransaction(UUID transactionId);
}
