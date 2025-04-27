package net.skydiverlabs.cruiser.player.service.wallet;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import io.micronaut.transaction.annotation.Transactional;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.cruiser.player.domain.wallet.Transaction;
import net.skydiverlabs.cruiser.player.entity.wallet.*;
import org.jetbrains.annotations.NotNull;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;

@Singleton
public class WalletServiceImpl implements WalletService {
    private final WalletFindService walletFindService;
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    @Inject
    public WalletServiceImpl(WalletFindService walletFindService, WalletRepository walletRepository, TransactionRepository transactionRepository) {
        this.walletFindService = walletFindService;
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    @Transactional
    public @NotNull Transaction newTransaction(@NotNull UUID walletId, @NotNull String reference, @NotNull String currencyName, long amount, @NotNull String cause) {
        WalletEntity wallet = this.walletFindService.find(walletId).orElseThrow(EntityNotFoundException::new);

        UUID referencedId;
        try {
            referencedId = UUID.fromString(reference);
            return executeReferredTransaction(wallet, referencedId, currencyName, amount, cause);
        } catch (IllegalArgumentException ignored) {
        }

        return executeSingleTransaction(wallet, reference, currencyName, amount, cause);
    }

    private @NotNull TransactionEntity executeReferredTransaction(
            @NotNull WalletEntity wallet,
            @NotNull UUID referencedId,
            @NotNull String currencyName,
            long amount,
            @NotNull String cause
    ) {
        WalletEntity referencedWallet = this.walletRepository.findByPlayer_Id(referencedId).orElseThrow(EntityNotFoundException::new);

        if (amount > 0) { // wallet -> referencedWallet
            testSufficientAmount(wallet, currencyName, amount);
        } else { // referencedWallet -> wallet
            testSufficientAmount(referencedWallet, currencyName, -amount);
        }

        TransactionEntity transaction = createTransaction(wallet, referencedId.toString(), currencyName, -amount, cause);
        transferCurrencies(wallet, currencyName, amount);
        transferCurrencies(referencedWallet, currencyName, amount);
        return transaction;
    }

    private @NotNull TransactionEntity executeSingleTransaction(
            @NotNull WalletEntity wallet,
            @NotNull String reference,
            @NotNull String currencyName,
            long amount,
            @NotNull String cause
    ) {
        if (amount < 0) {
            testSufficientAmount(wallet, currencyName, -amount);
        }

        transferCurrencies(wallet, currencyName, amount);
        return createTransaction(wallet, reference, currencyName, amount, cause);
    }

    private @NotNull TransactionEntity createTransaction(
            @NotNull WalletEntity wallet,
            @NotNull String reference,
            @NotNull String currencyName,
            long amount,
            @NotNull String cause
    ) {
        TransactionEntity transaction = new TransactionEntity();
        transaction.setWallet(wallet);
        transaction.setReference(reference);
        transaction.setCurrencyName(currencyName);
        transaction.setAmount(amount);
        transaction.setTime(Timestamp.from(Instant.now()));
        transaction.setCause(cause);

        this.transactionRepository.save(transaction);
        return transaction;
    }

    private void transferCurrencies(
            @NotNull WalletEntity wallet,
            @NotNull String currencyName,
            long amount
    ) {
        // insufficient check happens before, here we just update

        for (CurrencyEntity currencyEntity : wallet.getCurrencyEntities()) {
            if(currencyEntity.getName().equals(currencyName)) {
                currencyEntity.setAmount(currencyEntity.getAmount() + amount);
                this.walletRepository.save(wallet);
                return;
            }
        }

        CurrencyEntity currencyEntity = new CurrencyEntity();
        currencyEntity.setName(currencyName);
        currencyEntity.setAmount(amount);
        wallet.getCurrencyEntities().add(currencyEntity);

        this.walletRepository.save(wallet);
    }

    private void testSufficientAmount(@NotNull WalletEntity wallet, @NotNull String currencyName, long amount) {
        if (!wallet.hasSufficientAmount(currencyName, amount)) {
            throw new HttpStatusException(HttpStatus.PRECONDITION_FAILED, "Insufficient account coverage for " + currencyName + ":" + amount + " in wallet " + wallet.getId());
        }
    }

    @Override
    public void revertTransaction(UUID transactionId) {
        throw new UnsupportedOperationException();
    }
}
