package com.elmaghraby.wallet.model;

/**
 * The kind of operation a {@link Transaction} represents.
 */
public enum TransactionType {
    /** Money added to a wallet from outside the system. */
    DEPOSIT,
    /** Money taken out of a wallet to outside the system. */
    WITHDRAW,
    /** Money moved from one wallet to another. */
    TRANSFER
}
