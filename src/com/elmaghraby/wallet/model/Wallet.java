package com.elmaghraby.wallet.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Objects;

public class Wallet {
    private String walletId;
    private User owner;
    private BigDecimal balance;
    private ArrayList<Transaction> transactions;

    public Wallet(String walletId, User owner, BigDecimal balance) {
        if(walletId == null || walletId.isBlank()) throw new IllegalArgumentException("Wallet ID cannot be null or blank.");

        this.walletId = walletId;
        this.owner = owner;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public void deposit(BigDecimal amount) {
        validatePositiveAmount(amount);

        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        validatePositiveAmount(amount);
        if(this.balance.compareTo(amount) <0 ) throw new IllegalArgumentException("Insufficient balance in wallet: " + walletId);

        this.balance = this.balance.subtract(amount);
    }

    public void addTransaction(Transaction tx) {
        Objects.requireNonNull(tx, "Transaction cannot be null");

        this.transactions.add(tx);
    }

    public String getWalletId() {
        return walletId;
    }

    public User getOwner() {
        return owner;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    private void validatePositiveAmount(BigDecimal amount) {
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Amount MUST be bigger than zero.");
    }

    @Override
    public String toString() {
        return "Wallet{walletId='" + walletId + "', owner=" + owner.getName() + ", balance=" + balance + "}";
    }
}
