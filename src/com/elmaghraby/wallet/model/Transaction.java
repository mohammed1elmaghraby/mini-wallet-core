package com.elmaghraby.wallet.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Transaction {
    private final String id;
    private final String fromWalletId;
    private final String toWalletId;
    private final BigDecimal fee;
    private final BigDecimal amount;
    private final TransactionType type;
    private final TransactionStatus status;
    private final LocalDateTime timeStamp;

    public Transaction(String toWalletId, String fromWalletId, BigDecimal amount, BigDecimal fee, TransactionType type, TransactionStatus status) {
        this.id = UUID.randomUUID().toString();
        this.toWalletId = toWalletId;
        this.fromWalletId = fromWalletId;
        this.amount = Objects.requireNonNull(amount, "Amount cannot be null");
        this.fee = Objects.requireNonNull(fee, "Fee cannot be null");
        this.type = Objects.requireNonNull(type, "Transaction type cannot be null");
        this.status = Objects.requireNonNull(status, "Transaction status cannot be null");
        this.timeStamp = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", from='" + fromWalletId + '\'' +
                ", to='" + toWalletId + '\'' +
                ", amount=" + amount +
                ", fee=" + fee +
                ", type=" + type +
                ", status=" + status +
                ", timestamp=" + timeStamp +
                '}';
    }
}
