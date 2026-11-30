package com.elmaghraby.wallet.strategy;

import java.math.BigDecimal;
/**
 * Defines the contract for transaction fee calculation algorithms (Strategy Pattern).
 *
 * <p>Decouples pricing rules from {@code TransferService}, allowing new fee tiers
 * (e.g., standard, VIP, promotional) to be added without modifying core transfer logic.
 */

public interface FeeStrategy {

    /**
     * Calculates the transaction fee for a given transfer amount.
     *
     * @param amount the positive monetary amount being transferred
     * @return the non-negative fee to be charged on top of the transfer amount
     * @throws IllegalArgumentException if {@code amount} is null or less than or equal to zero
     */
    public BigDecimal calculateFee(BigDecimal amount);
}
