package com.elmaghraby.wallet.service;

import com.elmaghraby.wallet.exception.InsufficientBalanceException;
import com.elmaghraby.wallet.exception.WalletNotFoundException;
import com.elmaghraby.wallet.model.*;
import com.elmaghraby.wallet.repository.WalletRepository;
import com.elmaghraby.wallet.strategy.FeeStrategy;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Orchestrates core wallet operations: deposits, withdrawals, and wallet-to-wallet transfers.
 *
 * <p>Depends strictly on {@link WalletRepository} and {@link FeeStrategy} abstractions
 * (Dependency Inversion Principle), keeping business logic isolated from storage and pricing details.
 */
public class TransferService {

    private final WalletRepository walletRepository;
    private final FeeStrategy feeStrategy;

    public TransferService(WalletRepository walletRepository, FeeStrategy feeStrategy) {
        this.walletRepository = Objects.requireNonNull(walletRepository, "WalletRepository cannot be null.");
        this.feeStrategy = Objects.requireNonNull(feeStrategy, "FeeStrategy cannot be null.");
    }

    /**
     * Adds funds to a target wallet and records a completed deposit transaction.
     */
    public synchronized Transaction deposit(String walletId, Money amount) {
        if (amount == null || !amount.isGreaterThanZero()) throw new IllegalArgumentException("Amount must be greater than zero.");
        Wallet wallet = getWalletOrThrow(walletId);

        wallet.deposit(amount.getAmount());

        // External deposits have no source wallet (fromWalletId = null) and zero fee
        Transaction tx = new Transaction(
                null,
                walletId,
                amount.getAmount(),
                BigDecimal.ZERO,
                TransactionType.DEPOSIT,
                TransactionStatus.COMPLETED
        );

        wallet.addTransaction(tx);
        walletRepository.save(wallet);
        return tx;
    }

    /**
     * Deducts funds from a wallet if sufficient balance exists; otherwise logs a FAILED transaction.
     */
    public synchronized Transaction withdraw(String walletId, Money amount) {
        if (amount == null || !amount.isGreaterThanZero()) throw new IllegalArgumentException("Amount must be greater than zero.");
        Wallet wallet = getWalletOrThrow(walletId);

        if (wallet.getBalance().compareTo(amount.getAmount()) < 0) {
            // Record the failed attempt in the audit trail before throwing
            Transaction failedTx = new Transaction(
                    walletId,
                    null,
                    amount.getAmount(),
                    BigDecimal.ZERO,
                    TransactionType.WITHDRAW,
                    TransactionStatus.FAILED
            );
            wallet.addTransaction(failedTx);
            walletRepository.save(wallet);

            throw new InsufficientBalanceException(walletId, wallet.getBalance(), amount.getAmount());
        }

        wallet.withdraw(amount.getAmount());

        Transaction completedTx = new Transaction(
                walletId,
                null,
                amount.getAmount(),
                BigDecimal.ZERO,
                TransactionType.WITHDRAW,
                TransactionStatus.COMPLETED
        );

        wallet.addTransaction(completedTx);
        walletRepository.save(wallet);
        return completedTx;
    }

    /**
     * Transfers funds from one wallet to another, applying the configured {@link FeeStrategy}.
     *
     * <p>The operations of this service are {@code synchronized}, so the balance check and the
     * debit/credit cannot interleave with another operation on the same service instance.
     */
    public synchronized Transaction transfer(String fromId, String toId, Money amount) {
        if (amount == null || !amount.isGreaterThanZero()) throw new IllegalArgumentException("Amount must be greater than zero.");

        if (Objects.equals(fromId, toId)) {
            throw new IllegalArgumentException("Source and destination wallet IDs must be different.");
        }

        Wallet fromWallet = getWalletOrThrow(fromId);
        Wallet toWallet = getWalletOrThrow(toId);

        Money fee = feeStrategy.calculateFee(amount);
        Money totalDebit = amount.add(fee);

        // Pre-validate balance so neither wallet is mutated if the sender cannot cover amount + fee
        if (fromWallet.getBalance().compareTo(totalDebit.getAmount()) < 0) {
            Transaction failedTx = new Transaction(
                    fromId,
                    toId,
                    amount.getAmount(),
                    fee.getAmount(),
                    TransactionType.TRANSFER,
                    TransactionStatus.FAILED
            );
            fromWallet.addTransaction(failedTx);
            walletRepository.save(fromWallet);

            throw new InsufficientBalanceException(fromId, fromWallet.getBalance(), totalDebit.getAmount());
        }

        // Execute the debit and credit together
        fromWallet.withdraw(totalDebit.getAmount());
        toWallet.deposit(amount.getAmount());

        Transaction completedTx = new Transaction(
                fromId,
                toId,
                amount.getAmount(),
                fee.getAmount(),
                TransactionType.TRANSFER,
                TransactionStatus.COMPLETED
        );

        // Attach the same immutable transaction record to both wallets' ledgers
        fromWallet.addTransaction(completedTx);
        toWallet.addTransaction(completedTx);

        walletRepository.save(fromWallet);
        walletRepository.save(toWallet);

        return completedTx;
    }

    private Wallet getWalletOrThrow(String walletId) {
        return walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException(walletId));
    }

}