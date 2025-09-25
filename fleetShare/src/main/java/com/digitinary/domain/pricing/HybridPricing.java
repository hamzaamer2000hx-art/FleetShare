package com.digitinary.domain.pricing;

import com.digitinary.domain.common.Distance;
import com.digitinary.domain.common.Money;
import com.digitinary.domain.trip.Trip;
import com.digitinary.domain.user.MembershipTier;

import java.time.Duration;

public class HybridPricing implements PricingStrategy{
    public Money price(Duration duration, Distance distance, MembershipTier tier) {
        double minutes = duration.toMinutes();
        double timeRate = tier == MembershipTier.PREMIUM ? 0.2 : 0.3;
        double distRate = tier == MembershipTier.PREMIUM ? 0.5 : 0.8;
        return new Money(minutes * timeRate + distance.getKm() * distRate);
    }

}
