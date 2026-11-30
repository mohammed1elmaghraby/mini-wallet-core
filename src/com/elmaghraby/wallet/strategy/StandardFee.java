package com.elmaghraby.wallet.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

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
    public BigDecimal calculateFee(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Amount must be greater than zero.");

        // Round to 2 decimal places (standard currency precision) using half-up rounding
        // to avoid fractional sub-cent discrepancies in ledger balances.
        return amount.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
}
