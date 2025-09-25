package com.digitinary.domain.user;

public enum MembershipTier {
    STANDARD(1.0), PREMIUM(0.8); // 20% discount for premium

    private final double discountMultiplier;

    MembershipTier(double discountMultiplier) {
        this.discountMultiplier = discountMultiplier;
    }

    public double getDiscountMultiplier() {
        return discountMultiplier;
    }
}
