package com.elmaghraby.wallet.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class Money {
    public static final String CURRENCY = "EGP";
    public static final int SCALE = 2;
    public static final RoundingMode FEE_ROUNDING = RoundingMode.HALF_UP;
    private final BigDecimal amount;

    private Money(BigDecimal amount){
        if(amount == null) {
            throw new IllegalArgumentException("Money cannot be null");
        }
        this.amount = amount;
    }

    public static Money of (BigDecimal money) {
        if(money == null) {
            throw new IllegalArgumentException("Money cannot be null");
        }
        if (money.stripTrailingZeros().scale() > SCALE) {
            throw new IllegalArgumentException("Money cannot have more than 2 decimal places");
        }
        BigDecimal normalized = money.setScale(SCALE);

        if (money.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("Money CANNOT be negative");

        return new Money(normalized);
    }

    public Money add(Money other) {
        Objects.requireNonNull(other, "Other money CANNOT be null");
        return Money.of(this.amount.add(other.amount));
    }

    public Money subtract(Money other) {
        Objects.requireNonNull(other, "Other money CANNOT be null");
        return Money.of(this.amount.subtract(other.amount));
    }

    public int compareTo(Money other) {
        return this.amount.compareTo(other.amount);
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public boolean isGreaterThanZero() {
        return amount.compareTo(BigDecimal.ZERO) > 0;
    }

    @Override
    public String toString() {
        return amount.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money)) return false;
        return this.amount.equals(((Money) o).amount);
    }

    @Override
    public int hashCode() {
        return amount.hashCode();
    }
}
