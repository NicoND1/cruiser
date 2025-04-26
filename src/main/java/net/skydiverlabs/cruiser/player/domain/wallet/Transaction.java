package net.skydiverlabs.cruiser.player.domain.wallet;

import net.skydiverlabs.cruiser.domain.Identifiable;
import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.sql.Timestamp;
import java.util.UUID;

public interface Transaction extends Identifiable {
    /**
     * Happens in database transaction session
     * @return The associated Wallet ID
     */
    @NotNull UUID getWalletId();

    /**
     * The reference to the origin of this transaction.
     * This might either be a name of the npc, or the {@link Player#getId() player id}.
     * @return The {@link String reference}
     */
    @NotNull String getReference();

    @NotNull String getCurrencyName();

    long getAmount();

    @NotNull String getCause();

    @NotNull Timestamp getTime();
}
