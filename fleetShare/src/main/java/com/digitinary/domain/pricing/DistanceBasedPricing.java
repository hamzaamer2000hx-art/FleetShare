package com.digitinary.domain.pricing;

import com.digitinary.domain.common.Distance;
import com.digitinary.domain.common.Money;
import com.digitinary.domain.trip.Trip;
import com.digitinary.domain.user.MembershipTier;

import java.time.Duration;

public class DistanceBasedPricing implements PricingStrategy {
    private final double ratePerKm;

    public DistanceBasedPricing(double ratePerKm) {
        this.ratePerKm = ratePerKm;
    }

    @Override
    public Money price(Duration duration, Distance distance, MembershipTier tier) {
        double amount = distance.getKm() * ratePerKm;
        return new Money(amount);
    }

}
