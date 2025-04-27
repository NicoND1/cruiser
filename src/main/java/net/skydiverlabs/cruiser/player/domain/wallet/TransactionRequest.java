package net.skydiverlabs.cruiser.player.domain.wallet;

import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Transaction Request", description = "Holds parameters to create a new transaction")
@Serdeable
public class TransactionRequest {
    private UUID walletId;
    private String reference;
    private String currencyName;
    private long amount;
    private String cause;

    public UUID getWalletId() {
        return this.walletId;
    }

    public String getReference() {
        return this.reference;
    }

    public String getCurrencyName() {
        return this.currencyName;
    }

    public long getAmount() {
        return this.amount;
    }

    public String getCause() {
        return this.cause;
    }
}
