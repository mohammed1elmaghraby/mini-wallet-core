package com.elmaghraby.wallet.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * A wallet that belongs to a {@link User}, holding a balance and a history of transactions.
 * <p>
 * {@link #deposit} and {@link #withdraw} only change the balance. They do NOT record a
 * {@link Transaction}; the caller is expected to create one and add it with
 * {@link #addTransaction(Transaction)}.
 */
public class Wallet {
    private String walletId;
    private User owner;
    private BigDecimal balance;
    private final List<Transaction> transactions;

    /**
     * Creates a wallet with a zero opening balance and an empty transaction history.
     *
     * @param walletId unique wallet id; must not be null or blank
     * @param owner    the user who owns this wallet; must not be null
     * @throws IllegalArgumentException if walletId is null or blank, or owner is null
     */
    public Wallet(String walletId, User owner) {
        this(walletId, owner, BigDecimal.ZERO);
    }

    /**
     * Creates a wallet with the given opening balance and an empty transaction history.
     *
     * @param walletId unique wallet id; must not be null or blank
     * @param owner    the user who owns this wallet; must not be null
     * @param balance  the opening balance; must not be null or negative
     * @throws IllegalArgumentException if any argument is invalid
     */
    public Wallet(String walletId, User owner, BigDecimal balance) {
        if (walletId == null || walletId.isBlank()) {
            throw new IllegalArgumentException("Wallet ID cannot be null or blank.");
        }
        if (owner == null) {
            throw new IllegalArgumentException("Wallet owner cannot be null.");
        }
        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Opening balance cannot be null or negative.");
        }

        this.walletId = walletId;
        this.owner = owner;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    /**
     * Adds money to the balance.
     *
     * @param amount the amount to add; must be greater than zero
     * @throws IllegalArgumentException if amount is null, zero or negative
     */
    public void deposit(BigDecimal amount) {
        validatePositiveAmount(amount);

        this.balance = this.balance.add(amount);
    }

    /**
     * Removes money from the balance.
     *
     * @param amount the amount to remove; must be greater than zero
     * @throws IllegalArgumentException if amount is null, zero or negative,
     *                                  or if it exceeds the current balance
     */
    public void withdraw(BigDecimal amount) {
        validatePositiveAmount(amount);
        // compareTo is used instead of equals: BigDecimal.equals also compares scale (2.0 != 2.00).
        if(this.balance.compareTo(amount) <0 ) throw new IllegalArgumentException("Insufficient balance in wallet: " + walletId);

        this.balance = this.balance.subtract(amount);
    }

    /**
     * Appends a transaction to this wallet's history.
     *
     * @param tx the transaction to record; must not be null
     * @throws NullPointerException if tx is null
     */
    public void addTransaction(Transaction tx) {
        Objects.requireNonNull(tx, "Transaction cannot be null");

        this.transactions.add(tx);
    }

    /** @return the unique wallet id */
    public String getWalletId() {
        return walletId;
    }

    /** @return the user who owns this wallet */
    public User getOwner() {
        return owner;
    }

    /** @return the current balance */
    public BigDecimal getBalance() {
        return balance;
    }

    /**
     * @return a read-only view of this wallet's transactions; use
     *         {@link #addTransaction(Transaction)} to record a new one
     */
    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    /**
     * Shared guard for money operations.
     *
     * @throws IllegalArgumentException if amount is null, zero or negative
     */
    private void validatePositiveAmount(BigDecimal amount) {
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Amount MUST be bigger than zero.");
    }

    @Override
    public String toString() {
        return "Wallet{walletId='" + walletId + "', owner=" + owner.getName() + ", balance=" + balance + "}";
    }
}
