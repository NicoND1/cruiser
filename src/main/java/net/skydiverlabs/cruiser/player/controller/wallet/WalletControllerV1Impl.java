package net.skydiverlabs.cruiser.player.controller.wallet;

import io.micronaut.http.annotation.Controller;
import io.micronaut.security.annotation.Secured;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.beater.controller.AbstractController;
import net.skydiverlabs.beater.domain.request.RequestResult;
import net.skydiverlabs.cruiser.player.domain.wallet.Transaction;
import net.skydiverlabs.cruiser.player.domain.wallet.TransactionDto;
import net.skydiverlabs.cruiser.player.domain.wallet.TransactionRequest;
import net.skydiverlabs.cruiser.player.domain.wallet.WalletDto;
import net.skydiverlabs.cruiser.player.entity.wallet.WalletEntity;
import net.skydiverlabs.cruiser.player.service.wallet.WalletFindService;
import net.skydiverlabs.cruiser.player.service.wallet.WalletService;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Controller("/wallet")
@Secured("ROLE_API")
public class WalletControllerV1Impl extends AbstractController implements WalletControllerV1 {
    private final WalletFindService walletFindService;
    private final WalletService walletService;

    @Inject
    public WalletControllerV1Impl(WalletFindService walletFindService, WalletService walletService) {
        this.walletService = walletService;
        this.walletFindService = walletFindService;
    }

    @Override
    public RequestResult<WalletDto> find(@NotNull UUID id) {
        WalletEntity walletEntity = this.walletFindService.find(id).orElseThrow(EntityNotFoundException::new);
        return successResult(walletEntity, WalletDto::of);
    }

    @Override
    public RequestResult<WalletDto> findByPlayer(@NotNull UUID id) {
        WalletEntity walletEntity = this.walletFindService.findByPlayer(id).orElseThrow(EntityNotFoundException::new);
        return successResult(walletEntity, WalletDto::of);
    }

    @Override
    public RequestResult<TransactionDto> create(@NotNull TransactionRequest request) {
        Transaction transaction = this.walletService.newTransaction(
            request.getWalletId(),
            request.getReference(),
            request.getCurrencyName(),
            request.getAmount(),
            request.getCause()
        );
        return successResult(transaction, TransactionDto::of);
    }
}