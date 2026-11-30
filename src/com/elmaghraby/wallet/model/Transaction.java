package com.elmaghraby.wallet.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * An immutable record of a single wallet operation (deposit, withdrawal or transfer).
 * <p>
 * Once created, a transaction cannot be changed. The id and timestamp are
 * generated automatically at construction time.
 */
public class Transaction {
    private final String id;
    private final String fromWalletId;
    private final String toWalletId;
    private final BigDecimal fee;
    private final BigDecimal amount;
    private final TransactionType type;
    private final TransactionStatus status;
    private final LocalDateTime timeStamp;

    /**
     * Creates a new transaction with a random unique id and the current time as its timestamp.
     * <p>
     * Note the parameter order: the destination wallet comes BEFORE the source wallet.
     * The wallet ids are not validated, so a transaction with no counterpart
     * (for example a deposit, which has no source wallet) may pass {@code null}.
     *
     * @param toWalletId   id of the wallet receiving the money
     * @param fromWalletId id of the wallet sending the money
     * @param amount       the amount moved; must not be null
     * @param fee          the fee charged; must not be null
     * @param type         the kind of operation; must not be null
     * @param status       the outcome of the operation; must not be null
     * @throws NullPointerException if amount, fee, type or status is null
     */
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

    /** @return the unique id generated for this transaction */
    public String getId() {
        return id;
    }

    /** @return the amount moved, excluding the fee */
    public BigDecimal getAmount() {
        return amount;
    }

    /** @return whether the transaction completed or failed */
    public TransactionStatus getStatus() {
        return status;
    }

    /** @return the local date and time at which the transaction was created */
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
