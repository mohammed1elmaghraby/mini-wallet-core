package com.elmaghraby.wallet.exception;

/**
 * Thrown when an operation references a wallet ID that does not exist in storage.
 */
public class WalletNotFoundException extends RuntimeException {

    public WalletNotFoundException(String walletId) {
        super("Wallet not found with ID: " + walletId);
    }
}