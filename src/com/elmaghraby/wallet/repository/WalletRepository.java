package com.elmaghraby.wallet.repository;

import com.elmaghraby.wallet.model.Wallet;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Defines the persistence contract for {@link Wallet} entities (Repository Pattern).
 *
 * <p>Decouples domain and service logic from the underlying storage mechanism,
 * allowing seamless swaps between in-memory maps, file storage, or a relational database.
 */
public interface WalletRepository {
    /**
     * Persists a new wallet or updates an existing wallet with the same ID.
     *
     * @param wallet the wallet entity to store; must not be null
     * @throws NullPointerException if {@code wallet} is null
     */
    void save(Wallet wallet);

    /**
     * Retrieves a wallet by its unique identifier.
     *
     * @param walletId the ID of the wallet to look up
     * @return an {@link Optional} containing the matching wallet, or {@link Optional#empty()} if not found
     */
    Optional<Wallet> findById(String walletId);

    /**
     * Returns all wallets currently held in storage.
     *
     * @return a list of all stored wallets (empty list if none exist)
     */
    List<Wallet> findAll();
}
