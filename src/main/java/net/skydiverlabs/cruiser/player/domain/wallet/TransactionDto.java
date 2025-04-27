package net.skydiverlabs.cruiser.player.domain.wallet;

import com.google.common.base.Preconditions;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.sql.Timestamp;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Transaction", description = "Transaction (DTO)")
@Serdeable
public class TransactionDto implements Transaction {

    private UUID id;
    private UUID walletId;
    private String reference;
    private String currencyName;
    private long amount;
    private String cause;
    private Timestamp time;

    public static @Nullable TransactionDto ofNullable(@Nullable Transaction transaction) {
        if (transaction == null) {
            return null;
        }

        return new TransactionDto(
                transaction.getId(),
                transaction.getWalletId(),
                transaction.getReference(),
                transaction.getCurrencyName(),
                transaction.getAmount(),
                transaction.getCause(),
                transaction.getTime()
        );
    }

    public static @NotNull TransactionDto of(@NotNull Transaction transaction) {
        Preconditions.checkNotNull(transaction);
        return ofNullable(transaction);
    }

    @Override
    @Schema(description = "ID of the entity")
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull UUID getWalletId() {
        return this.walletId;
    }

    @Override
    public @NotNull String getReference() {
        return this.reference;
    }

    @Override
    public @NotNull String getCurrencyName() {
        return this.currencyName;
    }

    @Override
    public long getAmount() {
        return this.amount;
    }

    @Override
    public @NotNull String getCause() {
        return this.cause;
    }

    @Override
    public @NotNull Timestamp getTime() {
        return this.time;
    }
}