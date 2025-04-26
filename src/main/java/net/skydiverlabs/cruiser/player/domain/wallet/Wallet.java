package net.skydiverlabs.cruiser.player.domain.wallet;

import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface Wallet extends Identifiable {
    @NotNull List<Currency> getCurrencies();

    default boolean hasSufficientAmount(@NotNull String currencyName, long amount) {
        for (Currency currency : getCurrencies()) {
            if (currency.getName().equals(currencyName)) {
                return currency.getAmount() >= amount;
            }
        }
        return false;
    }
}