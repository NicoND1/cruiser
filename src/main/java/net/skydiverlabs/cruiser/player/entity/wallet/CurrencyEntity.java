package net.skydiverlabs.cruiser.player.entity.wallet;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import net.skydiverlabs.cruiser.player.domain.wallet.Currency;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Entity
@Table
@Setter
@NoArgsConstructor
@ToString
public class CurrencyEntity implements Currency {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private long amount;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull String getName() {
        return this.name;
    }

    @Override
    public long getAmount() {
        return this.amount;
    }
}