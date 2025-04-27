package net.skydiverlabs.cruiser.player.domain.wallet;

import com.google.common.base.Preconditions;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Currency", description = "Currency (DTO)")
@Serdeable
@Introspected
public class CurrencyDto implements Currency {
    private UUID id;
    private String name;
    private long amount;

    public static @Nullable CurrencyDto ofNullable(@Nullable Currency currency) {
        if (currency == null) {
            return null;
        }

        return new CurrencyDto(
            currency.getId(),
            currency.getName(),
            currency.getAmount()
        );
    }

    public static @NotNull CurrencyDto of(@NotNull Currency currency) {
        Preconditions.checkNotNull(currency);
        return ofNullable(currency);
    }

    @Override
    public @NotNull String getName() {
        return this.name;
    }

    @Override
    @Schema(description = "Amount")
    public long getAmount() {
        return this.amount;
    }

    @Override
    @Schema(description = "ID of the entity")
    public @NotNull UUID getId() {
        return this.id;
    }
}
