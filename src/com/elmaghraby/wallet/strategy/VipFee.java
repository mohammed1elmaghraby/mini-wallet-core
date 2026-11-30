package com.elmaghraby.wallet.strategy;

import java.math.BigDecimal;

/**
 * Zero-fee strategy for privileged accounts or promotional transfers.
 */
public class VipFee implements FeeStrategy {
    @Override
    public BigDecimal calculateFee(BigDecimal amount) {
        // Still enforce positive-amount validation to honor the FeeStrategy contract
        // (Liskov Substitution Principle) rather than silently accepting invalid inputs.
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Amount must be greater than zero.");

        return BigDecimal.ZERO;
    }
}
