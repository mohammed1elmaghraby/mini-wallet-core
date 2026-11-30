package com.elmaghraby.wallet.model;

/**
 * The final outcome of a {@link Transaction}.
 */
public enum TransactionStatus {
    /** The operation succeeded and balances were updated. */
    COMPLETED,
    /** The operation was rejected or errored; balances were not changed. */
    FAILED
}
