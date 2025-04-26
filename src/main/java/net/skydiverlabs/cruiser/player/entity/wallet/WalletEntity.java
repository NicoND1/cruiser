package net.skydiverlabs.cruiser.player.entity.wallet;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import net.skydiverlabs.cruiser.player.domain.wallet.Currency;
import net.skydiverlabs.cruiser.player.domain.wallet.Wallet;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

@Entity
@Table
@Setter
@NoArgsConstructor
@ToString
public class WalletEntity implements Wallet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @OneToMany(orphanRemoval = true, fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<CurrencyEntity> currencies;

    @OneToOne
    private PlayerEntity player;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull List<Currency> getCurrencies() {
        return this.currencies.stream().map(Currency.class::cast).toList();
    }

    public @NotNull List<CurrencyEntity> getCurrencyEntities() {
        return this.currencies;
    }

    public @NotNull PlayerEntity getPlayer() {
        return this.player;
    }
}