package com.elmaghraby.wallet.exception;

import java.math.BigDecimal;

/**
 * Thrown when a wallet lacks enough funds to cover a withdrawal or a transfer plus its fee.
 */
public class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException(String walletId, BigDecimal currentBalance, BigDecimal requiredAmount) {
        super(String.format(
                "Insufficient balance in wallet '%s': available=%s, required=%s",
                walletId, currentBalance, requiredAmount
        ));
    }
}