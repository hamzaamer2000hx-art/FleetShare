package com.digitinary.domain.common;

import java.math.BigDecimal;
import java.util.Objects;

public class Money {
    private final BigDecimal amount;

    public Money(double value) { this.amount = BigDecimal.valueOf(value); }

    public Money add(Money other) {
        return new Money(this.amount.add(other.amount).doubleValue());
    }
    public Money subtract(Money other) {
        return new Money(this.amount.subtract(other.amount).doubleValue());
    }
    public Money multiply(double factor) {
        return new Money(this.amount.multiply(BigDecimal.valueOf(factor)).doubleValue());
    }

    @Override
    public String toString() { return amount + " JD"; }
}
