package net.skydiverlabs.cruiser.player.service.wallet;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.cruiser.player.entity.PlayerRepository;
import net.skydiverlabs.cruiser.player.entity.wallet.TransactionRepository;
import net.skydiverlabs.cruiser.player.entity.wallet.WalletEntity;
import net.skydiverlabs.cruiser.player.entity.wallet.WalletRepository;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

@Singleton
public class WalletFindServiceV1 implements WalletFindService {
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final PlayerRepository playerRepository;

    @Inject
    public WalletFindServiceV1(
            WalletRepository walletRepository,
            TransactionRepository transactionRepository,
            PlayerRepository playerRepository
    ) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
        this.playerRepository = playerRepository;
    }

    @Override
    public @NotNull Optional<WalletEntity> find(@NotNull UUID id) {
        return this.walletRepository.findById(id);
    }

    @Override
    public @NotNull Optional<WalletEntity> findByPlayer(@NotNull UUID playerId) {
        Optional<WalletEntity> byPlayerId = this.walletRepository.findByPlayer_Id(playerId);
        if (byPlayerId.isPresent()) {
            return byPlayerId;
        }

        // create new wallet entity, fill with data (kinda hidrate :thumbs_up:)
        WalletEntity wallet = new WalletEntity();
        wallet.setPlayer(this.playerRepository.findById(playerId).orElseThrow(EntityNotFoundException::new));
        wallet.setCurrencies(new ArrayList<>());

        this.walletRepository.save(wallet);

        return Optional.of(wallet);
    }
}
