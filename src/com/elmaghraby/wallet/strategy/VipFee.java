package com.elmaghraby.wallet.strategy;

import com.elmaghraby.wallet.model.Money;

import java.math.BigDecimal;

/**
 * Zero-fee strategy for privileged accounts or promotional transfers.
 */
public class VipFee implements FeeStrategy {
    @Override
    public Money calculateFee(Money amount) {
        // Still enforce positive-amount validation to honor the FeeStrategy contract
        // (Liskov Substitution Principle) rather than silently accepting invalid inputs.
        if (amount == null || !(amount.isGreaterThanZero()) ) throw new IllegalArgumentException("Amount must be greater than zero.");

        return Money.of(BigDecimal.ZERO);
    }
}
