package com.elmaghraby.wallet.strategy;

import com.elmaghraby.wallet.model.Money;

import java.math.BigDecimal;

/**
 * Calculates a percentage-based transaction fee using fixed rate.
 */
public class StandardFee implements FeeStrategy{
    // Stored as a decimal fraction (e.g., 0.01 represents a 1% fee)
    private final BigDecimal rate;

    /**
     * Creates a percentage fee strategy.
     *
     * @param rate the non-negative decimal rate (e.g., {@code new BigDecimal("0.01")} for 1%)
     * @throws IllegalArgumentException if {@code rate} is null or negative
     */
    public StandardFee (BigDecimal rate) {
        if(rate == null || rate.compareTo(BigDecimal.ZERO) < 0 ) throw new IllegalArgumentException("Fee rate cannot be null or negative");

        this.rate = rate;
    }

    @Override
    public Money calculateFee(Money amount) {
        if (amount == null || !(amount.isGreaterThanZero()) ) throw new IllegalArgumentException("Amount must be greater than zero.");

        // Round to 2 decimal places (standard currency precision) using half-up rounding
        // to avoid fractional sub-cent discrepancies in ledger balances.
        return Money.of(amount.getAmount().multiply(rate).setScale(Money.SCALE, Money.FEE_ROUNDING));
    }
}
