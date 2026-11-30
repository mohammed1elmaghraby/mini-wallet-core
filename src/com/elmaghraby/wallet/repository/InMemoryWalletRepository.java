package com.elmaghraby.wallet.repository;

import com.elmaghraby.wallet.model.Wallet;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory implementation of {@link WalletRepository} backed by a {@link ConcurrentHashMap}.
 *
 * <p>Provides O(1) average-time lookup and insertion by wallet ID. Data lives only
 * for the duration of the JVM process.
 */
public class InMemoryWalletRepository implements WalletRepository {

    // Maps each unique walletId to its corresponding Wallet instance
    // ConcurrentHashMap keeps the map itself safe if several threads use the repository
    private final Map<String, Wallet> storage = new ConcurrentHashMap<>();

    @Override
    public void save (Wallet wallet) {
        Objects.requireNonNull(wallet, "Wallet cannot be null");

        // Upsert behavior: inserts if new, overwrites reference if walletId already exists
        storage.put(wallet.getWalletId(), wallet);
    }

    @Override
    public Optional<Wallet> findById(String walletId) {
        if (walletId == null || walletId.isBlank()) {
            return Optional.empty();
        }
        // Wraps a potentially null lookup result in Optional to force explicit
        // absence handling in the service layer instead of risking NullPointerException
        return Optional.ofNullable(storage.get(walletId));
    }

    @Override
    public List<Wallet> findAll() {
        // Return a copy so callers cannot add or remove entries in the internal map
        // (the Wallet objects themselves are still shared references)
        return new ArrayList<>(storage.values());
    }
}
