package net.skydiverlabs.cruiser.player.domain.wallet;

import com.google.common.base.Preconditions;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Wallet", description = "Wallet (DTO)")
@Serdeable
@Introspected
public class WalletDto implements Wallet {

    private UUID id;
    private List<CurrencyDto> currencies;

    public static @Nullable WalletDto ofNullable(@Nullable Wallet wallet) {
        if (wallet == null) {
            return null;
        }

        return new WalletDto(
            wallet.getId(),
            wallet.getCurrencies().stream().map(CurrencyDto::of).toList()
        );
    }

    public static @NotNull WalletDto of(@NotNull Wallet wallet) {
        Preconditions.checkNotNull(wallet);
        return ofNullable(wallet);
    }

    @Override
    @Schema(description = "Currencies")
    public @NotNull List<Currency> getCurrencies() {
        return this.currencies.stream().map(Currency.class::cast).toList();
    }

    @Override
    @Schema(description = "ID of the entity")
    public @NotNull UUID getId() {
        return this.id;
    }
}
