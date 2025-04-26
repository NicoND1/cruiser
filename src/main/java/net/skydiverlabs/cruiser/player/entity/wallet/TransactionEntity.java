package net.skydiverlabs.cruiser.player.entity.wallet;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import net.skydiverlabs.cruiser.player.domain.wallet.Transaction;
import org.jetbrains.annotations.NotNull;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table
@Setter
@NoArgsConstructor
@ToString
public class TransactionEntity implements Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    private WalletEntity wallet;

    @Column(nullable = false)
    private String reference;

    @Column(nullable = false)
    private String currencyName;

    @Column(nullable = false)
    private long amount;

    @Column(nullable = false)
    private String cause;

    @Column(nullable = false)
    private Timestamp time;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull UUID getWalletId() {
        return this.wallet.getId();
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
