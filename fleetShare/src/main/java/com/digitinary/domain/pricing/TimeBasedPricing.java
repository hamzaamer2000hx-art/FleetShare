package com.digitinary.domain.pricing;

import com.digitinary.domain.common.Distance;
import com.digitinary.domain.common.Money;
import com.digitinary.domain.trip.Trip;
import com.digitinary.domain.user.MembershipTier;

import java.time.Duration;

public class TimeBasedPricing implements PricingStrategy {
    private final double ratePerMinute;

    public TimeBasedPricing(double ratePerMinute) {
        this.ratePerMinute = ratePerMinute;
    }

    @Override
    public Money price(Duration duration, Distance distance, MembershipTier tier) {
        double amount = duration.toMinutes() * ratePerMinute;
        return new Money(amount);
    }

}
